# 03｜API 契约

本目录描述当前 Controller 暴露的 HTTP 契约。路径和字段以 `server/src/main/java/**/controller`、DTO/VO 与实际 OpenAPI 为准；产品说明中的“应支持”不能替代当前接口事实。

## 通用协议

- 基础路径：`/api/app`。
- 成功响应：`{ "code": 0, "message": "success", "data": ... }`。
- 业务错误：通常 HTTP 400，响应 `code=1`；未登录的 `AUTH_REQUIRED` 为 HTTP 401；参数校验错误为 HTTP 400、`code=400`；未处理异常为 HTTP 500、`code=500`。
- 认证请求头：`X-Auth-Token`。当前用户由 Sa-Token 会话解析，接口不接受 `userId` 作为权限依据。
- 金额字段统一为整数分，名称使用 `*Cents`；日期时间请求使用无时区 ISO 本地日期时间字符串（例如 `2026-09-08T12:30`），服务端业务统计按 `Asia/Shanghai` 的自然日/月处理。
- 账单创建、还款和退款写请求应携带 `idempotencyKey`；当前 Service 对创建账单和退款执行幂等查询。账户 CRUD、H5 认证和账单编辑当前没有统一的幂等字段，重复提交边界必须在后续接口审计中单独确认。

## 当前接口清单

### 认证与用户

| 方法 | 路径 | 当前用途 |
| --- | --- | --- |
| GET | `/api/app/auth/password-key` | 获取 H5 密码 RSA 公钥 |
| GET | `/api/app/auth/captcha` | 创建一次性、5 分钟有效的图形验证码 |
| POST | `/api/app/auth/h5/register` | 注册 H5 账号；请求含 `account`、`encryptedPassword`、`captchaId`、`captchaCode` |
| POST | `/api/app/auth/h5/login` | 登录 H5 账号并返回 `token`、`userId`、`nickname` |
| POST | `/api/app/auth/wechat-mini/login` | 小程序提交 `uni.login` 的一次性 `code`，服务端换取微信身份并返回业务 token |
| POST | `/api/app/auth/logout` | 注销当前会话 |
| GET | `/api/app/user/profile` | 返回当前用户资料、创建时间、从最早有效账单业务日期起算的累计记账天数、头像状态和 `passwordConfigured`；没有有效账单时天数为 0 |
| PUT | `/api/app/user/profile` | 更新当前用户昵称和首次登录账号；首次无密码时请求还须含 RSA-OAEP 密文 `encryptedPassword`；选择新头像时额外传已完成上传的 `avatarFileId` |
| PUT | `/api/app/user/profile/password` | 更新当前用户密码；请求含 RSA-OAEP 加密后的 `encryptedPassword`，首次设置账号时同时传 `loginAccount` |
| GET | `/api/app/user/notification-configs` | 返回当前用户已配置的通知类型、`configured=true` 及解密后的 `notificationKey`；响应 `Cache-Control: no-store` |
| PUT | `/api/app/user/notification-configs/{type}` | 设置、替换或移除某类通知 Key；`type` 为可扩展大写类型，当前页面使用 `BARK`、`PUSHPLUS` |

通知配置写请求带 `idempotencyKey`（8–64 位英文字母、数字、`_`、`-`），设置时传 `encryptedKey`（与密码相同的 RSA-OAEP/SHA-256 公钥协议）及 `remove=false`；移除时仅传 `remove=true`。两种操作必须二选一。服务端依据当前会话定位用户并验证用户有效状态，不接受前端 `userId`；服务端再以 AES-256-GCM 加密入库。相同幂等键及同一请求可重试，同键不同请求返回冲突。通知中心读取当前用户的 Key 并回显，不在本地存储缓存；清空已配置字段并保存会提交移除操作，未修改的字段不提交。RSA-2048 OAEP-SHA256 限制明文至 190 字节。

小程序微信登录只接受一次性 `code`，服务端向微信换取 `open_id` 后按 `user_identity` 绑定或创建本地用户；前端不提交也不接收 `open_id`、`union_id` 或 `session_key`。

微信配置缺失时返回 `WECHAT_CONFIG_INVALID`；微信返回无效 code 时返回 `WECHAT_CODE_INVALID`；网络/响应解析失败时返回 `WECHAT_API_UNAVAILABLE`，均不透传微信原始错误信息。

H5 账号服务端会 trim 并转为小写，格式为 2–64 位英文字母或数字，不接受中文、空格或符号；客户端提交的是 RSA-OAEP 加密后的 `encryptedPassword`，解密后的密码要求 8–64 个字符且 UTF-8 不超过 72 字节。验证码校验成功后一次性消费，注册成功不会自动返回会话；首次注册的昵称默认等于规范化后的账号。

`GET /user/profile` 额外返回 `loginAccount` 和不含敏感信息的 `passwordConfigured`。已设置账号时资料更新接口只接受相同账号，任何改写均返回“账号已设置，不能修改”。账号和密码均为空的用户，须在首次资料保存时一并提供账号和加密密码，服务端在同一事务中写入；已有密码仍通过独立密码接口即时更新。服务端以当前会话用户过滤，并在应用层预检后由 `app_user.uk_app_user_login_account` 唯一索引兜底重复账号。资料和密码接口均不接受 `userId`。

### 首页、日历与资产

| 方法 | 路径 | 当前用途 |
| --- | --- | --- |
| GET | `/api/app/home/summary?month=YYYY-MM` | 月度支出、收入、结余、日均支出和当月账单 |
| GET | `/api/app/home/recent-transactions?beforeMonth=YYYY-MM` | 首页最近记账的双月分段查询；首次省略参数，后续以返回起始月作为排他游标 |
| GET | `/api/app/calendar?year=&month=` | 返回 42 格月历及每日收支标记 |
| GET | `/api/app/calendar/{date}` | 返回单日支出、收入、结余和账单 |
| GET | `/api/app/assets/overview` | 返回总资产、总负债、净资产及账户列表 |

首页日均支出当前按当月截至今天（含今天）或已结束月份天数作分母；未来月份分母为 0。转账和还款可出现在账单列表，但不计入收入/支出汇总。

最近记账首次返回业务时区当前月与上月。响应字段 `startMonth`、`endMonth` 标识本段覆盖范围，`hasMore` 表示这两个月之前是否仍有当前用户的未删除账单；后续请求把 `startMonth` 作为 `beforeMonth`，服务端按排他上界返回更早的连续两个月。

### 账户

| 方法 | 路径 | 请求/查询重点 |
| --- | --- | --- |
| GET | `/api/app/accounts` | 当前用户未删除账户 |
| POST | `/api/app/accounts` | `name`、`kind`、资金账户可带符号的 `balanceCents`，或信贷账户 `creditLimitCents`/可带符号的 `currentDebtCents`（欠款可超过额度），可选 `includedInNetAsset` |
| GET | `/api/app/accounts/{id}` | 当前用户账户详情 |
| PUT | `/api/app/accounts/{id}` | 编辑名称、金额和净资产标识；账户类型不可修改。已有资金账户的余额差额为正时记一笔收入，为负时记一笔支出，为零时不记账 |
| PUT | `/api/app/accounts/{id}/order` | `targetAccountId`、双方当前 `expectedSortOrder`/`targetExpectedSortOrder`、`idempotencyKey`；锁定并交换同类账户顺序 |
| DELETE | `/api/app/accounts/{id}` | 写入删除审计字段并逻辑删除；当前没有独立停用状态 |
| GET | `/api/app/accounts/{id}/transactions?type=&page=&pageSize=` | 账户流水分页，页大小服务端限制为 1–100 |
| POST | `/api/app/accounts/{id}/repayments` | `fundAccountId`、`amountCents`、`idempotencyKey`；目标 `{id}` 必须为信贷账户；来源资金账户余额允许低于 0，金额仍不得超过当前正向欠款 |

数据库没有账户名称唯一索引，但当前 `AccountService` 对同一用户的有效账户执行重名校验；接口返回的 `status=ACTIVE` 是 VO 展示字段，不是 `asset_account` 的物理列。

编辑资金账户时以事务锁定后的余额为基准，账户保存和差额账单同时成功或回滚。差额账单记在当前北京时间，备注为「账户余额调整」，计入普通收支统计。新建账户的初始余额和信贷账户欠款编辑不生成账单。

### 账单与退款

| 方法 | 路径 | 请求/查询重点 |
| --- | --- | --- |
| GET | `/api/app/transactions?month=&date=&accountId=&type=&page=&pageSize=` | 按月份、日期、账户、类型分页查询；月份和日期不能同时传 |
| POST | `/api/app/transactions` | 创建 `EXPENSE`、`INCOME`、`TRANSFER`、`REPAYMENT` |
| GET | `/api/app/transactions/{id}` | 账单、有效退款累计、当前有效金额和退款列表 |
| PUT | `/api/app/transactions/{id}` | 编辑账单并在事务中撤销旧余额影响后应用新影响 |
| DELETE | `/api/app/transactions/{id}` | 逻辑删除账单及有效退款，并恢复账户影响 |
| POST | `/api/app/transactions/{id}/refunds` | 仅支出/收入可退款；`amountCents` 不得超过剩余可退款金额 |
| DELETE | `/api/app/transactions/refunds/{refundId}` | 逻辑删除退款并重算原账单有效金额 |

账单请求字段为 `type`、`amountCents`、`accountId`、`fromAccountId`、`toAccountId`、`occurredAt`、`note`、`idempotencyKey`。支出使用资金或信贷账户 `accountId`，资金余额可低于 0；信贷支出可超过总额度，页面提示超出可用额度但仍允许保存。收入使用资金账户。转账使用两个不同的资金账户，还款使用资金账户到信贷账户；转账和还款可使资金余额低于 0。退款不是账单类型。

### 文件

| 方法 | 路径 | 当前用途 |
| --- | --- | --- |
| POST | `/api/app/files/upload-url` | 创建文件元数据并返回短时效 PUT URL；`originalName` 保存原始文件名，新对象 Key 为 `avatars/<上海时区yyyyMMdd>/<userId>/<原文件名主干>-<uuid>.<按内容MIME确定的扩展名>`；`fileHash` 为必传 SHA-256；同摘要已就绪头像直接返回 `READY`，前端不再 PUT |
| POST | `/api/app/files/{fileId}/complete` | 校验对象大小、SHA-256、声明 MIME 与图片文件头后确认文件为 READY，不替换当前头像 |
| GET | `/api/app/files/{fileId}/view-url` | 当前用户文件的短时效预览 URL |
| GET | `/api/app/files/avatar/view-url` | 当前用户头像预览 URL |
| DELETE | `/api/app/files/{fileId}` | 删除对象并逻辑删除元数据 |

账单附件的数据库枚举已预留 `TRANSACTION_ATTACHMENT`，但当前业务 Service/前端不应把它当成首版可用能力。

资料响应的 `avatarFileUrl` 是稳定的 MinIO 对象 Key，不是完整 URL；页面只能通过头像预览接口取得短时效 `viewUrl`。文件预览响应同时返回当前用户自己的 `objectKey`，用于刷新前端资料状态，不能拿它拼接 MinIO 地址。上传和预览 URL 由后端以内网 `MINIO_ENDPOINT` 签名；生产环境返回给客户端前会将 URL 前缀替换为 `MINIO_PUBLIC_URL_PREFIX`，对象路径、查询签名和 10 分钟有效期不变。

## 维护规则

接口变化必须同步 DTO/VO、`app/src/utils/api.ts` 或文件工具、页面 loading/失败重试、权限测试和对应迭代档案。没有真实接口联调证据时，只能记录 `PARTIAL`、`BLOCKED` 或 `NOT_RUN`。

## 交易编辑与退款边界补充（2026-09-08）

PUT transactions/{id} 不覆盖原创建 idempotencyKey；还款编辑在事务内先撤销旧影响，再校验信贷账户仍有足够正向欠款可还，资金账户余额可为负。退款幂等键重复但金额不同返回 IDEMPOTENCY_CONFLICT。删除退款取得原账单锁后必须重新锁定读取有效退款，防止等待期间已删除的记录再次扣款。occurredAt 年份限定 1000–9999，以匹配 MySQL DATETIME 范围。

## 独立物品（2026-09-28）

新增 /api/app/items 查询、创建、详情、退役和删除，写入必须携带幂等键，全部归属当前登录用户，不信任前端userId。完整请求、计算口径与失败语义见 [items.md](items.md)。

## 待办清单（2026-09-30）

独立用户待办、重复发生项、完成历史、Bark/pushplus 到期提醒和逐次发送记录见 [ha-todo.md](ha-todo.md)。DEV 合成用户真实 HTTP 已验证 CRUD、重复完成、幂等与跨用户拒绝；外部平台真实送达待验。

## 账单与账户删除（2026-10-04）

账单、账户删除使用限定 ID、当前用户、`deleted=0` 的显式 UPDATE，同时写入删除和更新审计并校验影响行数；不能用 `updateById` 写 `@TableLogic` 字段。账单删除与有效金额的余额撤销、关联退款删除保持同一事务。已删除/他人记录返回不存在，重复删除不再撤销余额；账户删除保留历史账单。接口路径和响应结构不变。

历史版本可能出现 `deleted_at IS NOT NULL AND deleted=0` 的记录，须用 [只读审计 SQL](../../sql/audit-logical-delete.sql) 定位并结合实际账务逐笔核对，不能据删除时间推算次数或批量修正余额。详见 [整改迭代](../10-iterations/2026/10/logical-delete-fix/README.md)。


## 独立彩票（V12）

见[彩票功能规范](lottery.md)，默认无权限，独立于账本，官方结果本地持久化。
