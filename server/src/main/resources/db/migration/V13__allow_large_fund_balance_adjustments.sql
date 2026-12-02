-- 余额调整记录的差额可能超过手动记账的单笔上限。
ALTER TABLE transaction_detail
  DROP CHECK ck_transaction_detail_amounts,
  ADD CONSTRAINT ck_transaction_detail_amounts CHECK (
    original_amount > 0
    AND (
      original_amount <= 99999999999
      OR (
        transaction_type IN ('INCOME', 'EXPENSE')
        AND idempotency_key IS NOT NULL
        AND idempotency_key LIKE 'balance-adjustment:%'
      )
    )
    AND amount >= 0
    AND amount <= original_amount
  );
