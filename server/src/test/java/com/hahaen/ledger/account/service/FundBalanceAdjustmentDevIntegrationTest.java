package com.hahaen.ledger.account.service;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.hahaen.ledger.account.dto.AccountRequest;
import com.hahaen.ledger.common.exception.BusinessException;
import com.hahaen.ledger.common.security.CurrentUser;
import com.hahaen.ledger.todo.service.TodoReminderWorker;
import com.hahaen.ledger.transaction.entity.TransactionDetail;
import com.hahaen.ledger.transaction.mapper.TransactionDetailMapper;
import com.hahaen.ledger.transaction.service.TransactionService;
import com.hahaen.ledger.transaction.vo.TransactionVO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.mockito.MockedStatic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mockStatic;

@SpringBootTest(properties = "logging.file.path=target/balance-adjustment-dev-logs")
@ActiveProfiles("dev")
@EnabledIfSystemProperty(named = "balance.adjustment.dev.verify", matches = "true")
class FundBalanceAdjustmentDevIntegrationTest {
    @Autowired JdbcTemplate jdbc;
    @Autowired AccountService accounts;
    @Autowired TransactionService transactions;
    @Autowired PlatformTransactionManager manager;
    @MockitoBean TodoReminderWorker worker;
    @MockitoSpyBean TransactionDetailMapper transactionMapper;

    @Test
    @Transactional
    void recordsOnlyFundBalanceDifferencesAndSupportsZeroTargetAndLargeDifferences() {
        long userId = createUser();
        try (var current = asUser(userId)) {
            long accountId = Long.parseLong(accounts.create(fund(10_000L)).id());
            long creditId = Long.parseLong(accounts.create(credit(0L)).id());
            accounts.update(creditId, credit(1_000L));
            assertEquals(0, transactions.list(null, null, null, null, 1, 10).total());

            assertEquals(12_000L, accounts.update(accountId, fund(12_000L)).balanceCents());
            assertEquals(12_000L, accounts.update(accountId, fund(12_000L)).balanceCents());
            assertEquals(0L, accounts.update(accountId, fund(0L)).balanceCents());
            assertEquals(0L, accounts.update(accountId, fund(0L)).balanceCents());
            assertEquals(0L, accounts.get(accountId).balanceCents());
            assertEquals(List.of(2_000L), amounts(accountId, "INCOME"));
            assertEquals(List.of(12_000L), amounts(accountId, "EXPENSE"));

            long max = AccountService.MAX_CENTS;
            assertEquals(-max, accounts.update(accountId, fund(-max)).balanceCents());
            assertEquals(max, accounts.update(accountId, fund(max)).balanceCents());
            assertEquals(max, accounts.get(accountId).balanceCents());
            assertEquals(List.of(2_000L, 2 * max), amounts(accountId, "INCOME"));
            assertEquals(List.of(12_000L, max), amounts(accountId, "EXPENSE"));
        }
    }

    @Test
    void rollsBackDatabaseWritesWhenTheAdjustmentCannotBeInserted() {
        long userId = IdWorker.getId();
        doReturn(0).when(transactionMapper).insert(any(TransactionDetail.class));
        assertThrows(BusinessException.class, () -> new TransactionTemplate(manager).executeWithoutResult(status -> {
            insertUser(userId);
            try (var current = asUser(userId)) {
                long accountId = Long.parseLong(accounts.create(fund(10_000L)).id());
                accounts.update(accountId, fund(12_000L));
            }
        }));
        assertEquals(0, jdbc.queryForObject("SELECT COUNT(*) FROM app_user WHERE id=?", Integer.class, userId));
        assertEquals(0, jdbc.queryForObject("SELECT COUNT(*) FROM asset_account WHERE user_id=?", Integer.class, userId));
        assertEquals(0, jdbc.queryForObject("SELECT COUNT(*) FROM transaction_detail WHERE user_id=?", Integer.class, userId));
    }

    private List<Long> amounts(long accountId, String type) {
        return transactions.list(null, null, accountId, type, 1, 10).items().stream()
                .map(TransactionVO::amountCents).sorted().toList();
    }

    private long createUser() {
        long id = IdWorker.getId();
        insertUser(id);
        return id;
    }

    private void insertUser(long id) {
        jdbc.update("INSERT INTO app_user (id, nickname) VALUES (?, ?)", id, "余额调整回归夹具");
    }

    private static MockedStatic<CurrentUser> asUser(long userId) {
        var current = mockStatic(CurrentUser.class);
        current.when(CurrentUser::id).thenReturn(userId);
        current.when(CurrentUser::optionalId).thenReturn(userId);
        current.when(CurrentUser::optionalName).thenReturn("余额调整回归夹具");
        return current;
    }

    private static AccountRequest fund(long balance) {
        return new AccountRequest("回归资金账户", "FUND", balance, null, null, true);
    }

    private static AccountRequest credit(long debt) {
        return new AccountRequest("回归信贷账户", "CREDIT", null, 10_000L, debt, true);
    }
}
