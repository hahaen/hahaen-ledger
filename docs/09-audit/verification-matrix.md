# 当前验证矩阵

更新日期：2026-09-30。状态只表示当前工作区实际证据：`PASS`=已执行且符合预期；`PARTIAL`=部分完成；`FAIL`=已执行但不符合预期；`BLOCKED`=外部条件不可得；`NOT_RUN`=尚未执行。

## 2026-09-30：生产通知密钥配置示例

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 示例与变量绑定 | PASS（静态） | `deploy/haji-prod.env.example` 已包含 `NOTIFICATION_KEY_AES_KEY` 占位；`application.yml` 读取该变量，Compose 读取服务器 `/home/hahaen/haji-prod.env`。 |
| 生产环境设置与运行 | NOT_RUN | 本轮未访问服务器或写入真实密钥，生产配置与启动状态未核验。 |

## 2026-09-30：通知中心顶部卡片

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 个人中心同款顶部卡片 | PASS | 复用 `profile-hero` 渐变、圆角、标题和装饰圆环，表单沿用 20px 间距；[H5 实际截图](../../app/tests/evidence/notification-center-card-20260930.png)。 |
| 类型检查与双端构建 | PASS | 本轮 `pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin` 均退出码 0。 |
| 微信实际视觉 | NOT_RUN | 未运行微信开发者工具/真机，仅完成生产构建。 |

## 2026-09-30：通知中心与 Key 回显

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 独立通知中心与入口顺序 | PASS | 个人中心恢复仅资料功能；H5 实际“我的”页顺序为个人中心、通知中心、关于与帮助。 |
| Key 回显、加密与隔离 | PASS | 6 项后端定向/DEV集成通过；真实HTTP读取两类Key与原合成值一致，数据库仍为AES密文，跨用户返回空、删除后不回显，响应禁止缓存。 |
| 类型检查、转发与双端构建 | PASS | TypeScript、微信转发18/18、H5与微信小程序生产构建。 |
| H5画面与实际保存/再次进入 | PARTIAL | 实际登录态空配置画面已核对两个选填框和固定保存按钮；点击控制超时，未在真实账号写入合成Key，重入回显由DEV HTTP验证。 |
| 微信交互 | NOT_RUN | 微信开发者工具及真机尚未验收。 |

详见 [通知中心迭代](../10-iterations/2026/09/notification-center/README.md)。

## 2026-09-29：通用通知配置

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| V9 与表结构 | PASS | 当前 DEV Flyway 由 V8 升至 V9；`information_schema` 核对主表 14 列、关系表 5 列、`utf8mb4_general_ci` 和 Entity 列集合。 |
| 加密、归属、幂等与生命周期 | PASS | Java 25 定向及隔离集成共 6 项通过；真实 HTTP/DB 验证 RSA 输入、AES 密文、未登录拒绝、重复请求、软删除与重新配置，合成数据已清理。 |
| 前端静态与构建 | PASS | `pnpm run typecheck`、H5 和微信小程序生产构建成功；输入框未提供密码小眼睛。 |
| 后端普通全量测试 | FAIL | Java 25 `mvn -q test` 运行 74 项，旧 `LoggingProfileConfigTest` 仍按 Windows 路径断言，当前 macOS DEV 路径不同；2 项 DEV 显式测试跳过。 |
| 真实页面与通知发送 | PARTIAL / NOT_RUN | H5 旧 8080 进程访问资料页返回 500，通知区视觉/点击无法验收；微信工具和真机未运行。本轮无 Bark/pushplus 发信能力，真实投递未执行。 |

详见 [迭代档案](../10-iterations/2026/09/notification-config/README.md)。

## 2026-09-29：物品清单价格显示实际净成本

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 列表金额来源 | PASS（代码） | 清单行改读 `netCostCents`；服务端在役取购入价、退役扣除二手售价，详情仍保留原购入价。 |
| 前后端定向检查与双端构建 | PASS | 物品前端测试 5/5、Java 25 `ItemServiceTest`、类型检查、H5 和微信小程序构建均成功。 |
| H5 只读示例画面 | PASS（示例） | 原价 3,000 元、售价 3,200 元的退役相机，清单显示 -200 元；[截图](../../app/tests/evidence/item-list-net-cost-20260929.png)。 |
| 真实登录态与微信页面 | PARTIAL / NOT_RUN | 示例页未连接真实后端；真实 H5 登录态、微信开发者工具及真机未验收。 |

详见 [迭代档案](../10-iterations/2026/09/item-list-net-cost/README.md)。

## 2026-09-29：已退役物品重新服役

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 状态切换、清空售价与成本重算 | PASS | `ItemServiceTest` 14 项定向通过；真实 DEV HTTP 重新服役后主表两列读回 NULL，响应按购入价恢复净成本。 |
| 归属、重复提交、状态变化冲突 | PASS | 隔离合成用户集成测试通过跨用户拒绝、同键重试、旧请求与再次退役冲突；测试数据清理。 |
| V8 与前端构建 | PASS | DEV Flyway V8 执行；前端 9 项定向测试、类型检查、H5/微信构建通过。 |
| H5/微信实际点击与视觉 | NOT_RUN | Chrome 已找到一件退役物品，但浏览器点击控制超时；微信开发者工具及真机未运行。 |
| V8 关系表结构 | PASS | DEV `information_schema` 已核对 5 列、中文注释和公共字段可空/默认值。 |
| 前端全量测试 | PASS | 87 项通过。 |
| 后端全量测试 | FAIL | 68 项中 `LoggingProfileConfigTest` 在 macOS 下断言 Windows 固定日志路径失败；物品定向及真实 DEV 集成测试通过。 |

详见 [迭代档案](../10-iterations/2026/09/item-reactivation/README.md)。

## 2026-09-29：物品价格输入去掉整元 .00

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 新增占位、编辑回显代码与金额回归 | PASS | 两个购买价格输入框占位均为 `0`；编辑调用 `inputYuan`；定向测试 9/9 通过，明确覆盖 0、整元和有角分。 |
| 类型检查与双端构建 | PASS | `pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin` 均完成。 |
| 真实 H5 登录态新增/编辑视觉 | NOT_RUN | 本次未在真实登录页面打开表单。 |
| 微信开发者工具及真机视觉 | NOT_RUN | 仅完成小程序构建。 |

详见 [迭代档案](../10-iterations/2026/09/item-price-input-format/README.md)。

## 2026-09-20：正式 MinIO 预签名 PUT 代理修复

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 正式 Nginx 配置备份与修改 | PASS | `/home/hahaen/nginx/conf.d/default.conf` 已备份；仅补充 MinIO PUT 代理的 Connection、chunked transfer 和请求体大小配置。 |
| Nginx 配置测试与 reload | PASS | 服务器 `docker exec nginx nginx -t` 成功，随后已执行 `docker exec nginx nginx -s reload`。 |
| 正式域名 SigV4 PUT | PASS | 随机临时对象经 `https://hahaen.xyz/minio-api/` 返回 HTTP 200；MinIO 读回成功并清理。 |
| 真实 H5 头像文件链路 | PASS | 2026-09-19 16:45:39 UTC 真实日志连续显示 `upload-url 200`、预签名 MinIO PUT 200、`complete 200`、`view-url 200` 和对象 GET 200。 |
| 资料保存按钮 | NOT_RUN | 本次只验收头像文件上传、确认和预览链路，未点击资料保存按钮。 |

详见 `docs/10-iterations/2026/09/minio-presigned-put-proxy/`。

## 2026-09-19：生产后端日志挂载到宿主机

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 宿主机与容器日志目录映射 | PASS（配置/静态） | `docker-compose.prod.yml` 将 `/home/hahaen/log/haji` 映射到容器相同路径；Jenkins 使用该 Compose 文件部署。 |
| Compose 配置解析 | NOT_RUN | 尚未使用生产服务器 Docker Compose 实际解析配置。 |
| 生产文件写入与持久性 | NOT_RUN | 未部署或重建容器，尚无宿主机落盘证据。 |

详见 `docs/10-iterations/2026/09/prod-log-host-bind/`。

## 2026-09-19：MinIO 正式环境文件回显 URL

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 内网存储 Endpoint 与客户端签名 URL 分离 | PASS（代码/静态） | 后端继续用 `MINIO_ENDPOINT` 执行对象操作和签名；签名 URL 返回前将来源前缀改为 `MINIO_PUBLIC_URL_PREFIX`。 |
| 生产公网前缀配置 | PASS（配置/静态） | `application-prod.yml` 要求部署环境提供 `MINIO_PUBLIC_URL_PREFIX`；Nginx 示例去掉 `/minio-api` 路径前缀并代理到同一内部 Endpoint。 |
| Maven 编译/打包 | PASS（跳过测试） | `cd server; mvn -q -DskipTests package` exit 0；仅证明编译/打包，不代表签名链路可用。 |
| 自动化测试 | NOT_RUN | 本轮未运行 Maven 测试。 |
| 生产 Nginx、真实签名 URL 与客户端回显 | NOT_RUN | 未访问正式服务器验证 Nginx 生效配置、签名 PUT/GET 和 H5/微信端加载；部署与运行态验收仍需在生产环境执行。 |

详见 `docs/10-iterations/2026/09/minio-public-preview-url/`。

## 2026-09-19：新增记账页 H5 触摸滚动

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| H5 iOS 滚动样式 | PASS（静态） | H5 条件编译为 `.entry-content` 增加 `-webkit-overflow-scrolling: touch`；微信小程序样式未改。 |
| 测试、类型检查与构建 | NOT_RUN | 本轮未执行自动化测试、TypeScript 检查或 H5/微信构建。 |
| H5 Safari 真机滑动与遮挡验收 | NOT_RUN | 尚未在用户设备复测；源代码样式不能替代实际触摸验收。 |

详见 `docs/10-iterations/2026/09/h5-entry-touch-scroll/`。

## 2026-09-19：账户余额允许为负及信贷支出

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 资金账户负余额和信贷支出 | PASS（代码/单测） | 53 项 Maven 测试通过；覆盖负资金支出、转账/还款透支、信贷消费/额度、溢缴退款和资产汇总。 |
| 前端回归与类型检查 | PASS | `node --test tests/*.test.mjs`：56/56；`pnpm run typecheck` 通过。 |
| H5/微信小程序构建 | PASS（仅构建） | `pnpm run build:h5` 与 `pnpm run build:mp-weixin` 完成；不代表运行态验收。 |
| V5 Migration 静态检查 | PASS（静态） | V1–V4 未修改；V5 允许资金余额、信贷欠款为负，也允许信贷欠款超过额度；额度本身不得为负。 |
| Flyway/MySQL/information_schema | NOT_RUN | 未执行 V5 或查询目标数据库迁移历史及实际 CHECK 约束。 |
| DEV API、H5 登录态与微信工具/真机 | NOT_RUN | 未执行真实接口、页面或设备验收。 |
| 规范与迭代档案同步 | PASS（静态） | 产品说明、数据库/API 文档、迭代索引及第三轮审计已更新。 |

详见 `docs/10-iterations/2026/09/negative-account-balances/`。

## 2026-09-19：MinIO 新上传对象 Key 命名

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 新头像对象 Key 格式 | PASS（静态） | `AppFileService` 生成 `avatars/<上海时区yyyyMMdd>/<userId>/<原文件名主干>-<UUID>.<内容MIME扩展名>`；用户归属仍按当前用户过滤。 |
| 数据库、API 与文档契约 | PASS（静态） | 无 Schema/API 字段变化；已同步文件存储说明、上传接口说明和本迭代档案。历史对象 Key 不迁移。 |
| 自动化测试和构建 | NOT_RUN | 本轮未执行 Maven/前端测试、类型检查或构建。 |
| 真实 MinIO 上传、确认与预览 | NOT_RUN | 未执行 MinIO 对象链路运行验收。 |

详见 `docs/10-iterations/2026/09/minio-date-filename-object-key/`。

## 2026-09-19：微信小程序全页面自定义导航对齐

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 品牌页头与微信胶囊同行 | PASS（静态/构建） | 共享导航组件按 `uni.getMenuButtonBoundingClientRect()` 设置实际 top/height；首页、日历、资产、我的品牌图标和标语水平排列；首次使用页品牌行也走同一定位。 |
| 次级页返回/标题栏对齐 | PASS（静态/构建） | 记账、账单详情、账户详情、帮助、协议和个人中心复用组件；编译产物包含组件 WXSS/WXML 和动态胶囊布局。 |
| 状态栏与安全区计算 | PASS（静态/构建） | 小程序顶部留白取状态栏与安全区较大值，避免累加；H5 CSS/标题内容保留既有排列。 |
| 前端回归与 TypeScript | PASS | 前端 55/55、`pnpm run typecheck`。 |
| H5 与微信小程序生产构建 | PASS（仅构建） | `pnpm run build:h5` 与 `pnpm run build:mp-weixin` 均完成。 |
| 微信开发者工具/真机画面 | NOT_RUN | 当前未在微信开发者工具导入产物；运行态像素对齐、刘海屏/非刘海屏尚未验证。详细档案：`docs/10-iterations/2026/09/wechat-custom-navigation-alignment/`。 |

## 2026-09-17：微信小程序静态图片外置以降低上传包体积

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| MinIO 固定视觉资源 | PASS | `haji/wx/` 下 8 个对象的匿名 HEAD 均为 HTTP 200，Content-Length 与本地原图逐一一致 |
| 小程序图片引用与原图保留 | PASS（静态） | 页面统一使用 `staticResource`；8 个原图已迁至 `app/offloaded-static-assets/wx/`，不在 uni-app 自动复制的 `src/static/` 中 |
| 前端回归、TypeScript 与小程序构建 | PASS | `pnpm exec node --test tests/*.test.mjs` 55/55、`pnpm run typecheck`、`pnpm run build:mp-weixin` 均完成 |
| 小程序构建目录尺寸 | PASS | `app/dist/build/mp-weixin` 实测 270.19 KB，小于报错接口的 2 MB 限制 |
| 微信开发者工具重新导入和上传 | NOT_RUN | 需用户基于本轮 `dist/build/mp-weixin` 产物执行实际上传 |
| 真机公网图片加载 | NOT_RUN | 未在真实微信网络环境加载图片 |

## 2026-09-17：微信小程序个人中心底部按钮可见性

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 个人中心保存/修改密码按钮结构 | PASS（静态） | `profile.wxml` 保留 `profile-save-action` 节点；页面脚本、文案和点击方法未改变 |
| 微信原生按钮外观兼容 | PASS（静态） | `styles.scss` 为保存和修改密码确认按钮写入明确 `#49ad9c` 背景色、白色文字并关闭 `::after`，避免 CSS 变量/原生伪元素造成白色空按钮 |
| 微信小程序头像主动选择上传 | PASS（静态+回归） | `profile.js` 使用 `chooseImage` 和 `uploadAvatarFromMiniPath`；临时文件摘要、图片头识别和预签名 PUT 已有回归；未调用微信资料接口 |
| 小程序文件信息 API 和预签名 PUT 兼容性 | PASS（静态+回归） | 使用 `getFileSystemManager().getFileInfo` 读取大小，由同一二进制内容计算 SHA-256；预签名 PUT 设置 `dataType: 'text'`；产物未残留 `uni.getFileInfo`，回归通过 |
| 前端回归、类型检查和双端构建 | PASS | 前端回归 52/52、`pnpm run typecheck`、H5 和微信小程序生产构建完成 |
| 微信开发者工具实际画面与点击 | BLOCKED / NOT_RUN | 当前 UI 自动化面未暴露可控制的原生微信开发者工具窗口，未进行真实小程序导入、登录态和点击验收 |

## 2026-09-15：微信小程序默认首页入口

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 默认首路由 | PASS（自动化回归） | `pages.json` 首项为 `pages/index/index`，首次使用页仍注册但不再是默认入口 |
| 启动成功跳转 | PASS（静态+自动化回归） | `App.vue` 启动和登录重试成功路径均不再跳转 `pages/first-use/first-use` |
| 前端回归、类型检查和微信小程序构建 | PASS | 前端回归 33/33、`pnpm run typecheck`、`pnpm run build:mp-weixin` 完成 |
| 真实微信工具重新启动确认 | NOT_RUN | 尚未重新打开微信开发者工具进行人工画面确认 |

## 2026-09-15：微信小程序默认登录链路修复

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 微信登录接口 | PASS（本机运行探针） | `AuthController` 暴露 `/api/app/auth/wechat-mini/login`；无效 code 实际经过微信 code2Session 并返回 `WECHAT_CODE_INVALID`，同时修复 `text/plain` 响应解析错误 |
| 微信身份绑定 | PASS（单测） | 首次登录创建无 H5 凭证的 `app_user` 和 `user_identity`，已有身份复用原用户 |
| 微信安全边界 | PASS（静态） | 前端只提交一次性 code；AppSecret 仅服务端配置；session_key/open_id 不返回前端 |
| Token 失效自动重登 | PASS（前端回归） | 401/403 清理旧会话，MP-WEIXIN 重新 `uni.login`，刷新 Token 后只重试原请求一次 |
| H5 认证保持不变 | PASS（回归） | H5 `/api/app/auth/h5/login` 路径、验证码和密码载荷未改变 |
| 后端测试 | PASS | `mvn test` 47/47 |
| 前端回归、类型检查和双端构建 | PASS | 前端回归 42/42、`pnpm run typecheck`、H5/微信小程序构建完成 |
| 本机运行依赖 | PASS | MySQL/Redis/MinIO 可用，Flyway 当前版本 V4 |
| 真实微信首次登录 | PASS（运行态） | 微信开发者工具自动运行真实小程序，首次登录创建 1 条未删除 `user_identity` |
| 真实微信重复登录 | PASS（运行态） | 成功登录记录归属同一系统用户，身份关联未重复创建 |
| 真实 Token 后续业务请求 | PASS（运行态） | 真实 Token 访问账户和资料接口均 HTTP 200 |
| 真实 Token 失效自动重登 | PASS（运行态） | 删除临时 Token 映射后重新运行，成功登录记录增加；新 Token 访问业务接口 HTTP 200 |

## 2026-09-13：HTTP 临时认证兼容

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| HTTP 认证密码载荷 | PASS（代码+单测） | 认证页在浏览器不支持 Web Crypto 时，仅在后端显式允许下发送 `compatibilityPassword` 混淆载荷；请求 JSON 不使用明文字段。`H5AuthServiceTest` 4/4 覆盖开关关闭拒绝、HTTP 开启接受、HTTPS 拒绝和既有 RSA 注册。 |
| HTTPS 与个人中心密码保护 | PASS（静态+回归） | HTTPS 继续使用 RSA-OAEP；个人中心继续仅提交 `encryptedPassword`。前端回归 30/30、类型检查和 H5 构建均完成。 |
| 安全边界 | PARTIAL | HTTP 混淆不能防止中间人读取或篡改脚本/载荷，配置默认关闭，仅用于临时注册和登录；部署后必须关闭开关并启用 HTTPS。 |
| 真实 HTTP/HTTPS 认证 | NOT_RUN | 未在服务器上打开开关、重启服务或取得真实浏览器会话验证。 |

## 当前实现与静态核对

## 2026-09-13：Nginx 入口配置说明对齐

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| Jenkins、H5 与 API 路由示例 | PASS（静态） | `deploy/nginx/haji-api-location.conf.example` 已与最终入口统一：`/jenkins/` 保留 Jenkins 前缀，`/haji-api/` 去除公网前缀后访问后端 `/api/...`，其他路径回退 H5 `index.html`。 |
| 真实 Nginx 生效验证 | NOT_RUN | 本次未在服务器执行 `nginx -t`、reload、Jenkins 登录页、H5 路由或 API 请求探针。 |

## 2026-09-12：Jenkins 流水线兼容性修正

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| Gitee 分支参数与 Jenkinsfile 获取 | PARTIAL | `BRANCH=main` 后 Jenkins 已实际获取 `server/Jenkinsfile`；此前参数值为 `origin/main` 时产生重复 `origin/` 前缀，已改正。 |
| Timestamper 依赖 | PARTIAL | 控制台实际报出 `Invalid option type \"timestamps\"`；已从 `server/Jenkinsfile`、`app/Jenkinsfile` 移除非必要 `timestamps()`，待重新提交和构建验证。 |
| SSH、Docker Compose 与服务健康检查 | NOT_RUN | 流水线尚未解析并执行到部署阶段。 |

## 2026-09-12：数据库测试初始化基线

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 当前 V1–V4 迁移目录 | PASS（静态） | V1–V4 保留为当前测试阶段重新初始化数据库的完整结构来源，后续结构变化仍可新增版本迁移。 |
| 资产账户排序结构 | PASS（静态） | `sort_order` 和复合索引已写入当前资产账户建表脚本，新建基线不再执行旧数据回填。 |
| 头像对象 Key 结构 | PASS（静态） | `avatar_file_url` 已写入当前用户建表脚本，头像去重索引已写入文件表建表脚本，旧头像外键逻辑已移除。 |
| utf8mb4 排序规则 | PASS（静态） | V1–V4 显式声明 `utf8mb4_general_ci`；两个 Spring JDBC URL 也已统一。 |
| haji_dev 实际重建 | NOT_RUN | 当前本机 MySQL 的 `information_schema.SCHEMATA` 未发现 `haji_dev`，尚未执行重新建库/建表和 Flyway 验收。 |

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 文档目录全量清点 | `Get-ChildItem docs -Recurse -File`；当前审计覆盖 `docs/` 下全部文件（含本审计档案新增文件） | PASS |
| 文档相对链接 | 当前审计脚本检查所有 Markdown 相对链接 | PASS |
| 后端域与 Entity/Controller | `server/src/main/java/com/hahaen/ledger/{auth,user,file,account,asset,transaction,home,calendar}` | PASS（代码存在） |
| V1–V4 Migration 文件 | `server/src/main/resources/db/migration/` | PASS（文件静态存在） |
| V3/V4 Entity 与数据库字段 | `AssetAccount`、`TransactionDetail`、`TransactionRefund` 与对应 Migration | PASS（静态核对） |
| 当前用户与逻辑删除过滤 | `CurrentUser`、各 Service/Mapper 查询和删除逻辑 | PARTIAL（静态代码通过；真实跨用户 DB 查询未跑） |
| 账户名称规则 | V3 无数据库唯一索引；`AccountService.assertNameAvailable` 校验有效账户重名 | PARTIAL（存在并发唯一性竞态） |
| 账户余额/欠款编辑 | `AccountService.update` 与 V13 开发环境集成用例验证资金账户非零差额收支与回滚；信贷账户直接更新欠款 | PASS（真实 DEV MySQL） |
| H5 认证接口 | `AuthController`、`H5AuthService`、`CaptchaService`、`PasswordCryptoService` | PASS（代码存在） |
| 后端 Profile 文件日志目录 | `application-dev.yml` 与 `application-prod.yml` 分别通过 `logging.file.path` 设置开发、生产目录；`LoggingProfileConfigTest` 断言通过 | PARTIAL（真实环境文件写入未执行） |
| H5 与个人中心账号规则 | `AuthPage.vue`、`profile.vue`、`H5AuthService`、`ProfileService`；账号仅 2–64 位英文字母或数字，前端过滤且后端拒绝绕过 | PASS（前后端测试） |
| 首次注册默认昵称 | `H5AuthService.register` 使用规范化账号设置昵称 | PASS（`H5AuthServiceTest`） |
| 登录/注册密码显隐控件 | `app/src/components/AuthPage.vue`、`app/src/prototype.scss`；本机 H5 登录/注册页均可点击共享组件右侧 CSS 小眼睛切换掩码/明文 | PASS（页面级验证） |
| 登录/注册页说明文字 | `AuthPage.vue` 已移除微信自动登录与注册资料说明文字，仅保留认证字段和操作入口 | PASS（静态核对） |
| 登录/注册协议勾选与协议页 | `AuthPage.vue`、`LegalDocumentPage.vue`、`legalDocuments.ts`、`h5AuthGuard.ts`；未勾选不能提交，用户协议/隐私协议可未登录阅读 | PASS（前端流程回归） |
| 微信小程序认证 | `ledger.ts` 调用 `/api/app/auth/wechat-mini/login`；后端已实现 Controller、Service、身份绑定和审计，并已用微信开发者工具真实运行验证 | PASS（运行态） |
| H5 头像链路 | `FileController`、`AppFileService`、`MinioStorageService`、`utils/file.ts` | PARTIAL（文件头识别实际 JPEG/PNG/WebP/GIF 类型，不信任文件名/MIME；真实对象上传未在本次执行） |
| 账单附件 | Schema 预留 `TRANSACTION_ATTACHMENT`，当前业务页面/Service 未开放 | NOT_RUN |
| 底部导航设计稿对齐 | `app/src/prototype.scss`；本机只读视觉服务资产页 4 个导航项等宽 103px，导航整体和按钮均无边框/圆角/阴影，页面截图核对为连续白色底栏 | PARTIAL（视觉截图未持久化到 `app/tests/evidence/`） |

## 自动化与运行证据

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 后端测试 | `server`: `mvn test`；19 tests，0 failures/errors/skipped，BUILD SUCCESS | PASS |
| 前端类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | `VITE_API_BASE_URL=http://127.0.0.1:8080 pnpm run build:h5` 完成 | PASS |
| 微信小程序生产构建 | `VITE_API_BASE_URL=http://127.0.0.1:8080 pnpm run build:mp-weixin` 完成 | PASS（仅构建） |
| OpenAPI 暴露路径 | `GET http://127.0.0.1:8080/api-docs` 返回 200；包含当前 Controller 路径 | PASS（运行探针） |
| 未登录业务接口 | `GET /api/app/accounts` 返回 HTTP 401 | PASS（运行探针） |
| 验证码接口 | `GET /api/app/auth/captcha` 返回 HTTP 200 | PASS（运行探针） |
| MySQL 端口与 Schema | 当前无 3306 监听；未执行 `flyway_schema_history`/`information_schema` 对照 | BLOCKED |
| Redis 运行与会话 | 当前无 6379 监听；未执行跨重启会话恢复 | BLOCKED |
| MinIO 对象链路 | 当前无 9000 监听；未执行真实上传、确认、预览和删除 | BLOCKED |
| H5 有效会话刷新 | 未取得真实会话；未执行多路由刷新回归 | NOT_RUN |
| 微信开发者工具人工验收 | 未执行 | NOT_RUN |
| 320/375/414 逐区域设计截图 | 当前工作区未找到 `app/tests/evidence/*.png`；仅有视觉服务脚本和日志 | NOT_RUN |

## 2026-09-12 追加：登录注册协议

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 协议勾选、链接与未登录路由 | PASS | `node --test tests/page-flows.test.mjs` 28/28；回归检查认证组件双重提交拦截、协议路由注册和 H5 未登录白名单。 |
| 协议内容与实际处理范围 | PASS | 静态比对 H5 认证、验证码、登录日志、头像对象存储和现有前端能力；正文未将未开放的数据导出、账单附件、微信认证或广告统计写成当前能力。 |
| 类型检查与双端构建 | PASS | `pnpm run typecheck`、设定本地 API 基址后的 H5/微信小程序生产构建均成功。 |
| 320/375/414 与微信开发者工具视觉验收 | NOT_RUN | 本轮未产生真实运行时截图，不能由构建结果替代。 |

## 2026-09-12 追加：账号字符限制与注册昵称默认值

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 登录、注册与个人中心账号校验 | PASS | 前端输入过滤和提交校验、后端两处服务校验统一为 2–64 位英文字母或数字；前端流程回归 29/29。 |
| 后端越过前端保护 | PASS | `H5AuthServiceTest`、`ProfileServiceTest` 覆盖中文、点号、下划线、连字符拒绝；定向 12/12 与全量 40/40 均通过。 |
| 首次注册昵称 | PASS | 注册服务保存规范化账号为用户昵称，后端单测验证 `Demo123` 保存为 `demo123`。 |
| 类型检查与双端构建 | PASS | `pnpm run typecheck` 和注入本地 API 基址后的 H5/微信小程序生产构建通过。 |
| 真实认证与个人中心操作 | NOT_RUN | 未取得真实登录会话和浏览器/微信开发者工具运行证据。 |

## 2026-09-12 追加：头像真实图片类型识别

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 文件名/MIME 与真实内容不一致 | PASS（前端回归） | 文件名及声明为 PNG、JPEG 文件头的样例会申请 `image/jpeg`，与后端文件头校验一致。 |
| 支持格式与安全边界 | PASS（静态+回归） | 仅接受 JPEG、PNG、GIF、WebP 的固定文件头；未知或伪造内容仍拒绝。 |
| 前端回归、类型检查、H5/微信构建 | PASS | `node --test tests/page-flows.test.mjs` 24/24、`pnpm run typecheck`、H5/微信生产构建均完成。 |
| 真实 MinIO 上传 | NOT_RUN | 尚未取得可安全使用的 H5 登录态及可用 MinIO/CORS。 |

## 2026-09-12 追加：头像仅在资料保存后生效

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 上传完成与头像关联 | PASS（单元） | 文件完成和同图复用只返回 READY；不更新 `app_user.avatar_file_url`。 |
| 保存关联的归属校验 | PASS（单元） | `PUT /api/app/user/profile` 的可选 `avatarFileId` 必须属于当前用户、为 AVATAR、READY 且未删除，才在资料事务中保存对象 Key。 |
| 个人中心交互 | PASS（前端回归） | 选择后暂存文件 ID 并立即本地预览；资料 PUT 仍只在保存时发起。我的页顶部头像为纯展示，个人中心仍由设置列表入口进入。 |
| 后端与前端验证 | PASS | Maven 37/37、前端回归 25/25、类型检查、H5/微信生产构建均已执行成功。 |

## 2026-09-12 追加：我的页头像仅展示

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 顶部头像交互 | PASS（前端回归） | 头像没有点击事件；不跳转个人中心、不预览，也不触发选择、上传。 |
| 个人中心入口 | PASS（静态+回归） | 设置列表中的个人中心入口仍保留，资料管理能力未改变。 |
| 前端验证 | PASS | 页面回归 26/26、`pnpm run typecheck`、临时设置本地 API 地址后的 H5/微信小程序构建均通过。 |
| 真实设备预览 | NOT_RUN | 未使用真实登录态或微信开发者工具。 |

完整档案：[mine-avatar-preview-only](../10-iterations/2026/09/mine-avatar-preview-only/README.md)。

## 2026-09-12 追加：个人中心头像立即本地预览

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 选择后立即本地预览 | PASS（前端流程回归） | 页面上传成功后采用返回的短时 `viewUrl`。 |
| 保存前不更新资料 | PASS（前端流程回归） | 选择阶段资料请求列表为空，未发起 `PUT /api/app/user/profile`。 |
| 保存时关联头像 | PASS（前端流程回归） | 仅资料保存请求携带 `avatarFileId`。 |
| TypeScript 与双端构建 | PASS | `pnpm run typecheck` 与临时注入本地 API 地址后的 H5/微信小程序生产构建均成功。 |
| 数据库/Flyway | PASS（范围核对） | 无 Schema、Flyway、Entity 或资料保存事务变更。 |
| 真实 H5/MinIO 登录态 | NOT_RUN | 未执行真实文件上传或资料写入。 |

## 2026-09-12 追加：个人中心返回“我的”页

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 顶部返回与保存成功返回 | PASS（前端流程回归） | 页面只调用 `uni.switchTab({ url: '/pages/mine/mine' })`，不再引用通用返回函数。 |
| 数据库/Flyway | PASS（范围核对） | 无数据库、接口或后端变更。 |
| TypeScript 与双端构建 | PASS | `pnpm run typecheck` 与临时注入本地 API 地址后的 H5/微信小程序生产构建均成功。 |
| 真实 H5/微信路由操作 | NOT_RUN | 未使用真实会话或微信开发者工具。 |

## 2026-09-12 追加：个人中心保存成功自动返回

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 项目成功弹层与自动返回 | PASS（前端流程回归） | 资料保存成功后仅显示项目统一圆角弹层，配置 500ms 后切换到“我的”页。 |
| 成功提示唯一性 | PASS（前端流程回归） | 成功流程未调用系统 Toast，避免重复弹窗。 |
| 保存失败不跳转 | PARTIAL | 既有 catch 保持页面和重试提示；本次未专门注入失败响应。 |
| TypeScript 与双端构建 | PASS | `pnpm run typecheck` 与临时注入本地 API 地址后的 H5/微信小程序生产构建均成功。 |
| 数据库/Flyway | PASS（范围核对） | 无数据库、接口或后端变更。 |
| 真实 H5/微信操作 | NOT_RUN | 未使用真实会话或微信开发者工具。 |

## 2026-09-08 追加：H5 浏览器主应用图标

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| H5 favicon 声明 | `app/index.html` 的 `link[rel="icon"]` 指向 `/static/brand.png`，类型为 `image/png` | PASS |
| H5 开发入口图标资源 | 本机 `http://127.0.0.1:5173/static/brand.png` 返回 HTTP 200 和 `image/png` | PASS |
| H5 生产入口图标资源与透明底 | `app/dist/build/h5/index.html` 含构建指纹 favicon，构建 PNG 四角 alpha 为 0 | PASS |
| 发布环境缓存刷新 | 未部署到真实 CDN/生产域名 | NOT_RUN |

## 当前高风险项

1. 微信认证代码已补齐，但在真实微信开发者工具、数据库/Redis、合法域名和真实 Secret 验证前，不能作为生产认证已闭环发布。
2. 账户名称只有 Service 级重复校验，V3 没有数据库唯一约束；并发创建同名账户仍需产品/数据库决策。
3. Migration 文件存在不代表目标环境已经执行；必须在可用 MySQL 上补做 Flyway、`information_schema`、事务和并发验证。
4. `application-prod.yml` 对 H5 RSA 私钥使用生成兜底，部署必须显式注入固定私钥；安全检查不能只依赖默认配置。

## 2026-09-10 追加：退款记录删除失败修复

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 退款记录 DELETE 路径 | PASS（静态核对） | `TransactionController` 暴露 `/api/app/transactions/refunds/{refundId}`，前端调用路径一致 |
| 后端退款软删除与金额回算 | PASS（单元测试） | `TransactionServiceTest.deleteRefundSoftDeletesAndRestoresExpenseImpact` 通过；覆盖退款 `deleted=1`、账单有效金额和支出账户余额 |
| 前端删除后状态 | PASS（回归测试） | `page-flows.test.mjs` 新增场景通过；DELETE 成功后立即移除记录，详情刷新失败不回显旧记录，`saving=false`；详情首次生命周期不发送空账单 ID 请求 |
| 删除失败反馈与影响行数 | PASS（静态核对） | 前端展示后端业务错误；后端 `updateById` 影响行数不是 1 时抛出失败，不误报删除成功 |
| 前端类型检查 | PASS | `pnpm run typecheck` exit 0 |
| H5 生产构建 | PASS | `pnpm run build:h5` 完成 |
| 微信小程序生产构建 | PASS | `pnpm run build:mp-weixin` 完成 |
| Java 测试 | PASS | `mvn test`，26 tests，0 failures/errors/skipped |
| 真实登录态退款删除 | NOT_RUN | 当前未取得有效登录态；需在真实 H5/微信环境验证数据库事务和账户余额 |
| MySQL/Flyway 实际对照 | BLOCKED | 当前无可用 3306 监听，未执行真实库验证 |

## 2026-09-11 追加：累计记账天数按最早记账日统计

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 累计天数统计来源 | PASS（静态+单测） | `ProfileService` 使用当前用户最早 `transaction_detail.occurred_at` 的日期，不再使用 `app_user.created_at`。 |
| 用户隔离与逻辑删除 | PASS（静态核对） | `TransactionDetailMapper.selectEarliestActiveOccurredAt` 限定 `user_id`、`deleted=0`。 |
| 无账单和日期边界 | PASS | 无有效账单或未来最早日期返回 0；最早记账日按自然日含首日计算。`ProfileServiceTest` 3 项通过。 |
| 后端回归 | PASS | `server: mvn test`，29 tests，0 failures/errors/skipped。 |
| Schema/Flyway | PASS（范围核对） | 没有新增或修改 Migration。 |
| 真实个人资料接口与历史账单数据 | NOT_RUN | 未取得有效会话，也未连接 MySQL 执行真实数据复核。 |

## 2026-09-10 追加：首页重复加载请求修复

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| H5 首页首次加载调用链 | PASS（静态核对） | `App.vue` 已不在 H5 启动时调用 `ledger.refresh()`；`index.vue` 自动显示复用同月摘要，未命中时才通过 `onShow -> load -> ledger.refresh()` 加载 |
| 单次刷新请求组成 | PASS（静态核对） | `ledger.refresh()` 的 `Promise.all` 仅各调用一次 `/api/app/home/summary` 与 `/api/app/accounts` |
| 同月并发刷新合并 | PASS（回归测试） | `ledger.ts` 复用相同 `month` 的进行中 Promise；`node --test tests/page-flows.test.mjs` 验证仅产生一条账户和一条摘要请求 |
| 首页重复加载回归测试 | PASS | `app`: `node --test tests/page-flows.test.mjs` 17/17；包含 H5 启动不预取、首页同月摘要复用和同月并发刷新合并断言 |
| 前端类型检查 | PASS | `app`: `pnpm run typecheck` exit 0 |
| H5 生产构建 | PASS | 临时注入本地 API 地址后 `pnpm run build:h5` exit 0；仅有既有 Sass legacy-js-api 弃用警告 |
| 有效会话 Network 刷新验收 | NOT_RUN | 当前本机浏览器未取得可用测试会话，未将静态核对替代为运行时证据 |

## 2026-09-11 追加：首页最近记账双月分段加载

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 首段范围与后续游标 | PASS | `HomeService.recentTransactions` 未传游标时查询当前月和上月；传入 `beforeMonth` 作为排他上界，连续返回更早两个月。`HomeServiceTest` 覆盖 `2026-09` 游标得到 `2026-07` 至 `2026-08`。 |
| 查询归属与逻辑删除 | PASS（静态核对） | `TransactionDetailMapper.selectByPeriod` 与 `existsActiveBefore` 均限制 `user_id`、`deleted=0`；用户 ID 由 `CurrentUser` 获取。 |
| 首页触底追加 | PASS | `page-flows.test.mjs` 覆盖首段请求、使用 `startMonth` 请求下一段、ID 去重和 `hasMore=false` 停止，18/18 通过。 |
| 后端回归 | PASS | `server`: `mvn test`，27 tests，0 failures/errors/skipped。 |
| 前端类型检查与构建 | PASS | `pnpm run typecheck`、H5/微信小程序生产构建完成；构建有既有 Sass legacy-js-api 弃用警告。 |
| 真实登录态滑动联调 | NOT_RUN | 未取得有效测试会话，未执行网络面板和实际账单分页验证。 |

## 2026-09-10 追加：退款逻辑删除标识修复

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 真实退款行根因 | PASS | 开发 MySQL 只读核对目标退款：`deleted_at` 已设置而 `deleted=0`，因此 `selectActiveByTransaction` 的 `deleted=0` 条件仍返回该行；库内同类不一致退款共 3 条。 |
| 退款条件软删除 SQL | PASS（静态核对） | `TransactionRefundMapper.softDeleteById` 显式写入 `deleted=1` 及删除/更新审计字段，并以 `id AND deleted=0` 防止并发重复处理。 |
| 账单级联退款删除 | PASS（静态核对） | `TransactionService.delete` 与 `deleteRefund` 均改用同一条件软删除方法。 |
| 最后一笔退款后的交易标记 | PASS（单元测试） | `deleteRefund` 依据剩余有效退款回算 `hasRefund`；累计退款为 0 时置 0，交易行不显示“退”。 |
| 后端回归 | PASS | `server`: `mvn test`，26 tests，0 failures/errors/skipped。 |
| 已运行 8080 的真实 DELETE 复测 | NOT_RUN | 运行实例在修复编译前启动，未擅自重启或对用户账务重试写操作。 |


## 2026-09-08 追加：资产新增弹窗设计对齐

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 资产页新增弹窗 | `app/src/pages/assets/assets.vue` 已由类型选择弹窗调整为新增资产账户表单弹窗 | PASS（静态核对） |
| 旧新增页面跳转清理 | `account.vue` 新增模式已移除，记账页不再使用 `account/account?kind=...`；账户详情路由保留 | PASS（静态核对） |
| 弹窗视觉样式 | `app/src/prototype.scss` 已增加动态标题、铺满且缩小的类型 Tab、表单行、弱化占位文字和居中操作按钮，金额输入不附加钱币图标 | PARTIAL（未完成有效会话截图复核） |
| 账户创建接口与刷新 | 复用 `useLedger().createAccount` 和现有 `POST /api/app/accounts` | PASS（静态核对） |
| 数据库/后端/API | 本次未修改 | NOT_RUN |
| 前端类型检查 | `app` 执行 `pnpm typecheck`，exit 0 | PASS |
| H5 生产构建 | 临时设置本地 `VITE_API_BASE_URL` 后执行 `pnpm build:h5`，输出 `DONE Build complete.` | PASS |

## 2026-09-08 追加：资产账户顺序

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 顺序字段与初始化基线 | `V3__create_asset_account_table.sql`；`sort_order` 直接建表并默认 `0` | PASS（静态核对） |
| 新建账户默认末尾 | `AccountService.create` 使用同类最大 `sort_order + 1` | PASS（静态核对） |
| 同类账户换序接口 | `AccountController`、`AccountService.reorder`；当前用户、逻辑删除、类型和顺序冲突均校验 | PASS（静态核对） |
| 长按换序交互 | `assets.vue` 的 `@longpress`、类型隔离显示和成功刷新逻辑 | PASS（静态核对） |
| 换序交互视觉微调 | 移除顶部提示条；按长按类型隔离“交换”；`reorder-label` 缩小并提高对比度 | PASS（静态核对） |
| 不计入净资产角标 | `assets.vue` 在两类账户名称右侧按 `includedInNetAsset` 条件渲染“不计入” | PASS（静态核对） |
| 后端换序单元测试 | `AccountServiceTest` 覆盖交换和重复请求不反转；`mvn test` 19 tests 通过 | PASS |
| 前端类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | `app`: `VITE_API_BASE_URL=http://127.0.0.1:8080 pnpm run build:h5` 完成 | PASS |
| 微信小程序生产构建 | `app`: `VITE_API_BASE_URL=http://127.0.0.1:8080 pnpm run build:mp-weixin` 完成 | PASS（仅构建） |
| Flyway/MySQL 实际执行 | 当前无 3306 监听，未对照 `flyway_schema_history`/`information_schema` | BLOCKED |

## 2026-09-08 追加：账户 ID 精度修复

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 账户/流水 ID API 序列化 | `AccountVO`、`TransactionVO`、`RefundVO` 及相关认证、资料、文件 VO 改为字符串 ID | PASS（静态核对） |
| 前端路由和实体类型 | `app/src/utils/id.ts`；账户、账单详情、记账编辑及全局 Store 使用 string ID | PASS（静态核对） |
| 账户点击回归根因测试 | `AccountServiceTest`、`TransactionServiceTest` 增加字符串 ID 断言 | PASS |
| 前端类型检查 | `app` 执行 `pnpm typecheck`，exit 0 | PASS |
| 后端单元测试 | `server` 执行 `mvn test`，19 tests 全部通过 | PASS |
| 数据库结构/金额计算 | 本次未修改 | NOT_RUN |
| 有效登录态浏览器点击验收 | 未取得有效会话截图证据 | NOT_RUN |

## 2026-09-08 追加：账户详情布局

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 详情页顶部空间 | `account.vue` 与 `.account-page .screen-nav` 局部紧凑样式 | PASS（静态核对） |
| 删除账号 | 展示文案改为“删除账号”，仍调用既有逻辑删除接口 | PASS（静态核对） |
| 编辑弹窗 | 复用新增弹窗样式，移除类型 Tab | PASS（静态核对） |
| 前端类型检查 | `app`: `pnpm typecheck` exit 0 | PASS |
| H5 生产构建 | 临时设置本地 API 地址后 `pnpm build:h5` 完成 | PASS |
| 有效会话视觉验收 | 未取得有效登录态截图证据 | NOT_RUN |

## 2026-09-08 追加：前端金额展示统一

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 公共金额格式化 | app/src/utils/money.ts 的 formatYuan() 统一生成不带符号的文本；.00 移除，其余有效小数保留两位 | PASS（静态核对） |
| 金额场景覆盖 | 首页、日历、资产、账户详情、账单详情、退款、还款、交易列表和记账编辑/计算均已搜索并统一 | PASS（静态核对） |
| 空值和类型 | 数字、数字字符串、null、undefined、非法值均有安全结果；边界样例实测通过 | PASS |
| 原金额与接口 | 仅修改前端格式化和输入初始展示；后端、API、数据库和金额计算未修改 | PASS |
| 前端类型检查 | app: pnpm run typecheck exit 0 | PASS |
| H5 生产构建 | 临时本地 VITE_API_BASE_URL 后 pnpm run build:h5 完成 | PASS |
| 微信小程序生产构建 | 临时本地 VITE_API_BASE_URL 后 pnpm run build:mp-weixin 完成 | PASS |
| 真实会话视觉验收 | 未取得有效登录态截图及微信开发者工具人工证据 | NOT_RUN |

## 2026-09-08 追加：还款弹窗细节

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 金额货币符号 | 运行时金额展示和金额输入框均不再渲染 `¥` 或其他钱币图标 | PASS（静态核对） |
| 账户选择弹窗 | 标题缩小，账户列表固定高度并支持滚动 | PASS（静态核对） |
| 必填校验 | 还款账户和还款金额在确认前校验 | PASS（静态核对） |
| 默认选择状态 | 每次打开还款弹窗清空 `repayFundId` | PASS（静态核对） |

## 2026-09-08 追加：还款弹窗与账户选择

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 还款主弹窗 | `account.vue` 自定义还款弹窗，包含欠款、账户、金额和操作按钮 | PASS（静态核对） |
| 还款账户选择 | 展示有效资金账户和余额，选择后返回还款弹窗 | PASS（静态核对） |
| 还款业务接口 | 沿用既有还款接口、金额校验和幂等键 | PASS（静态核对） |
| 前端类型检查 | `app`: `pnpm typecheck` exit 0 | PASS |
| H5 生产构建 | 临时设置本地 API 地址后 `pnpm build:h5` 完成 | PASS |
| 有效会话视觉验收 | 未取得有效登录态截图证据 | NOT_RUN |

## 2026-09-08 追加：金额图标移除

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 公共金额展示组件 | app/src/components/MoneyDisplay.vue 统一只渲染金额数值和必要前缀，不渲染钱币图标 | PASS |
| 金额页面覆盖 | 首页、日历、资产、账户详情、账单详情、退款、还款、记账和公共交易行 | PASS（静态核对） |
| 小屏响应式 | 只读视觉服务在 320/375/414px 核对，三种宽度均无横向溢出，金额无图标换行或错位 | PASS |
| 间距和基线 | 公共 flex 布局统一金额数值的基线和不同字号下的显示效果，不再保留图标间距 | PASS（静态核对） |
| 金额输入 | 资产、账户、还款和记账输入框不再附加 `¥`，不影响提交值 | PASS（静态核对） |
| 前端类型检查 | app: pnpm run typecheck exit 0 | PASS |
| H5 生产构建 | 临时本地 API 地址后 pnpm run build:h5 完成 | PASS |
| 微信小程序生产构建 | 临时本地 API 地址后 pnpm run build:mp-weixin 完成 | PASS（仅构建） |
| 业务逻辑/API/数据库 | 本次未修改金额计算、接口、数据结构和后端 | PASS（范围核对） |
| 真实登录态/微信工具视觉验收 | 当前未取得真实会话和微信开发者工具 | NOT_RUN |
| 静态原型目录 | 项目规范定义为独立设计参考，不属于 app 构建入口，本次未修改 | NOT_RUN（范围外） |

## 2026-09-08 追加：删除账户确认弹窗

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 删除确认弹窗视觉 | `account.vue` 自定义圆角弹窗与 `account-delete-*` 样式 | PASS（静态核对） |
| 逻辑删除行为 | 确认按钮继续调用 `ledger.deleteAccount` | PASS（静态核对） |
| 有效会话视觉验收 | 未取得有效登录态截图证据 | NOT_RUN |

## 2026-09-08 核心页面原型与流程修复

| 项目 | 状态 | 证据/限制 |
| --- | --- | --- |
| 前端金额、日期及保存/竞态回归 | PASS | 9 项 Node tests |
| 后端交易/退款回归 | PASS | mvn test 24 项，交易 9 项 |
| 类型检查、H5/微信构建 | PASS | 临时本地 API 地址，非生产部署 |
| 页面截图、320/414 横向溢出 | PASS | core-pages-prototype/evidence；独立只读测试数据 |
| 资产和我的页面保护 | PASS | git diff 两页面无输出 |
| 真实核心账务闭环 | PARTIAL | 代码/单测完成，认证后的端到端未验证 |
| 登录后真实账务操作 | BLOCKED | 无可用测试登录会话/账号 |
| MySQL 并发、Flyway、Redis、MinIO、微信工具 | NOT_RUN | 不用构建或 Mockito 代替 |

详情见 [迭代记录](../10-iterations/2026/09/core-pages-prototype/README.md)。最终已执行验证无 FAIL 项。

## V5 启动校验修复（2026-09-08）

PASS：移除 V5 首行误加的 cd，恢复数据库既有 checksum 266153221；mvn test package 25 项测试通过。实际 DEV 启动验证 5 个迁移全部通过、Schema 保持 V5 且无需迁移、应用成功启动；临时 18080 未登录账户接口返回 401，验证后停止实例。未执行 repair 或修改数据库历史。记录：docs/10-iterations/2026/09/flyway-v5-checksum/README.md。

## 账单详情顶部对齐（2026-09-09）

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 顶部导航规格 | `app/src/prototype.scss` 将 `.detail-page .screen-nav` 纳入新增记账共用的紧凑导航选择器组 | PASS |
| 类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | 临时注入本地 API 地址后 `pnpm run build:h5` exit 0 | PASS |
| 只读视觉夹具 | 详情页与新增记账页均显示紧凑页头 | PASS |
| 真实登录态验收 | 原开发地址被认证页拦截，未取得有效会话 | BLOCKED |

## 账单详情删除弹窗样式统一（2026-09-09）

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 账单删除确认弹窗 | `app/src/pages/detail/detail.vue` 复用账户详情页圆角弹层结构与危险确认按钮 | PASS（静态核对） |
| 退款删除确认弹窗 | 账单详情页退款记录删除复用同一确认弹层，并保留原退款 DELETE 接口 | PASS（静态核对） |
| 删除业务/API/数据库 | 本次未修改既有删除接口、后端和数据库 | PASS（范围核对） |
| 前端类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | 临时注入本地 API 地址后 `pnpm run build:h5` 完成 | PASS |
| 微信小程序生产构建 | 临时注入本地 API 地址后 `pnpm run build:mp-weixin` 完成 | PASS（仅构建） |
| 只读视觉夹具交互 | 打开账单详情删除弹层并点击取消，未执行写入 | PASS |
| 有效登录态视觉验收 | 未取得有效会话截图 | NOT_RUN |

## 首页交互修正（2026-09-08）

首页“当前年/月 · 日均消费”为普通文字，不提供月份选择；最近记账右侧不显示刷新按钮。年月与查询范围在加载时按当前日期更新。类型检查、H5 构建 PASS。档案：docs/10-iterations/2026/09/home-static-month/README.md。

首页摘要布局修正（2026-09-09）：PASS。日均消费金额已覆盖金额组件的 `inline-flex`，在标题下方独占一行；本月支出/收入按内容宽度排列，避免两列被拉得过远；月份仍由 `localDateTime()` 动态生成并传入首页摘要接口。类型检查、H5 构建和独立只读视觉核对通过。档案：docs/10-iterations/2026/09/home-summary-layout-current-month/README.md。

首页最近记账设计稿对齐（2026-09-09）：PASS。日期标题恢复设计稿边距和字号，日期汇总保持单行右对齐；最近记账滚动容器、内容层和账单行统一为 `#f9fcfb` 浅薄荷底色。类型检查、H5 构建和独立只读视觉核对通过。档案：docs/10-iterations/2026/09/home-recent-list-design-alignment/README.md。

## 2026-09-09 追加：账单详情退款弹窗设计对齐

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 退款弹层结构 | `app/src/pages/detail/detail.vue` 使用退款专用弹层，包含把手、说明、金额输入和取消/确认双按钮 | PASS（静态核对） |
| 系统视觉样式 | `app/src/prototype.scss` 使用现有 30px 圆角、薄荷绿确认色、浅色取消色、阴影和安全区规则 | PASS（静态核对） |
| 默认退款金额 | `openRefund()` 回填 `inputYuan(effectiveCents)`，避免千分位文本直接提交 | PASS（静态核对） |
| 退款后详情金额 | 主金额显示 `effectiveCents`，不再重复渲染“当前有效金额”行 | PASS（静态核对） |
| 退款记录区 | 增加 `REFUND RECORD` 英文眉标题，并按系统暖色退款卡片展示累计退款和明细 | PASS（静态核对） |
| 退款业务/API/数据库 | 本次未修改退款接口、整数分、幂等、后端、数据库 | PASS（范围核对） |
| 前端回归测试 | `node --test tests/entry.test.mjs tests/page-flows.test.mjs`，15/15 | PASS |
| 前端类型检查 | `pnpm run typecheck` exit 0 | PASS |
| H5/微信小程序生产构建 | 两个构建均输出 `DONE Build complete.` | PASS |
| 本机视觉夹具 | Codex 内置浏览器访问本机服务返回 `ERR_BLOCKED_BY_CLIENT` | BLOCKED |
| 真实登录态退款验收 | 未取得有效登录态，未执行真实退款写入 | NOT_RUN |
## 编辑记账类型固定（2026-09-09）

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 编辑态类型回填与固定 | `app/src/pages/entry/entry.vue` 的 `loadForEdit()` 回填类型，`setType()` 拒绝编辑态切换 | PASS（静态核对） |
| 编辑态类型切换器 | 模板仅在 `!isEdit` 时渲染 `.entry-type` | PASS（静态核对） |
| 新增态类型切换 | 新增态 `setType('TRANSFER')` 回归用例通过 | PASS |
| 前端回归 | `node --test tests/page-flows.test.mjs tests/entry.test.mjs`，15/15 passed | PASS |
| 前端类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | 临时注入本地 API 地址后 `pnpm run build:h5` exit 0 | PASS |
| 微信小程序生产构建 | 临时注入本地 API 地址后 `pnpm run build:mp-weixin` exit 0 | PASS |
| 真实详情到编辑操作 | 未取得有效登录账单会话及微信开发者工具证据 | BLOCKED |

编辑页类型提示补充：编辑数据加载成功后，在标题下方显示“当前账单类型：{类型}记账”；15/15 回归、类型检查、H5 和微信小程序构建均通过，真实登录态操作仍为 BLOCKED。

还款类型提示样式补充：编辑页还款类型提示底色统一为既有还款样式的 `#fff4ed`，文字使用既有负债色。

放弃修改弹窗补充：编辑页已移除平台原生 `uni.showModal`，改用系统统一的自定义圆角确认弹层，并保留未保存内容保护逻辑。

## 2026-09-10 追加：日历页固定上半部分与账单独立滚动

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 日历上半部分固定 | `app/src/prototype.scss`：`.calendar-page` 使用 `height:100vh`、`overflow:hidden`；页头、月历卡片和日期标题 `flex-shrink:0` | PASS（静态核对） |
| 账单记录独立滚动 | `app/src/pages/calendar/calendar.vue` 使用 `scroll-view scroll-y`；`.calendar-transaction-list` 使用 `flex:1;height:0;min-height:0;overflow-y:auto` | PASS（静态核对） |
| 布局回归测试 | `node --test tests/calendar-layout.test.mjs tests/page-flows.test.mjs tests/entry.test.mjs`，19/19 | PASS |
| 前端类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | 临时注入本地 API 地址后 `pnpm run build:h5` 输出 `DONE Build complete.` | PASS |
| 独立只读运行时滚动 | 页面 `scrollTop=0`；记录滚动节点 `scrollTop=159.33`，日历页上半部分未移动 | PASS |
| PNG 截图证据 | 本次未生成可提交截图文件 | NOT_RUN |
| 微信开发者工具人工验收 | 本次未执行 | NOT_RUN |

## 2026-09-11 追加：H5 退出登录后的路由访问限制

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 登录/注册公开白名单 | PASS | `app/src/utils/h5AuthGuard.ts` 与 `auth-guard.test.mjs` 覆盖登录页、注册页和业务页路径识别。 |
| 无会话业务路由拦截 | PASS | 守卫监听 hash、popstate、pageshow；28/28 前端回归通过。 |
| 手动退出后的 H5 跳转 | PASS（静态+回归） | `mine.vue` 在 H5 注销清理后 `reLaunch` 到登录页。 |
| 微信小程序兼容 | PASS（构建） | 微信小程序生产构建通过，H5 守卫由条件编译隔离。 |
| 前端类型检查与双端构建 | PASS | `vue-tsc`、H5 和微信小程序生产构建均 exit 0。 |
| 真实 H5 登录态路由验收 | NOT_RUN | 未取得有效会话及浏览器运行证据。 |

## 2026-09-11 追加：我的页退出登录弹窗设计对齐

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 自定义确认弹层 | PASS | `app/src/pages/mine/mine.vue` 已替换 `uni.showModal`，复用系统圆角面板、遮罩、提示条与取消/危险确认按钮。 |
| 注销与重复提交保护 | PASS | `node --test tests/page-flows.test.mjs` 的新增用例验证确认后仅调用一次 `logout()`，完成后关闭弹层。 |
| 前端回归、类型检查和双端构建 | PASS | 页面回归 19/19，`pnpm run typecheck`、H5 和微信小程序生产构建均 exit 0。 |
| 只读运行时视觉验收 | BLOCKED | 内置浏览器访问本机视觉夹具返回 `ERR_BLOCKED_BY_CLIENT`，未生成截图。 |
| 真实登录态注销 | NOT_RUN | 未在真实会话下执行注销。 |

## 2026-09-11 追加：我的页个人中心设置行对齐

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 三项设置行视觉一致性 | PASS（静态核对） | 个人中心、关于与帮助、退出登录均使用 `button.setting-item` 和公共图标样式，避免平台组件渲染差异。 |
| 关于与帮助与退出登录入口 | PASS（静态核对） | 关于与帮助继续调用 `openHelp`；退出登录继续使用 `logout-item`、`openLogout` 及既有确认流程。 |
| 前端页面回归 | PASS | `node --test tests/page-flows.test.mjs`，20 tests passed；新增断言同时确认关于与帮助和退出登录的既有入口。 |
| TypeScript 类型检查 | PASS | `pnpm run typecheck`，exit 0。 |

## 2026-09-13 追加：H5 静态目录部署权限

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| H5 编译与产物检查 | PASS（Jenkins 构建日志） | `pnpm install`、类型检查和 `uni build -p h5 --mode production` 均完成；`dist/build/h5` 存在检查通过。 |
| Nginx 静态目录发布 | PARTIAL | 首次 `install -d` 失败已改为目录存在/可写检查；后续构建越过该步骤，但 `cp -a` 又因尝试保留 root 所有目标目录时间戳失败，现改为 `cp -R`。 |
| 修复后端到端 H5 发布 | NOT_RUN | 尚待 Jenkins 拉取 `cp -R` 修复后重新构建，验证复制、Nginx 重载与公网访问。 |

## 2026-09-11 追加：个人中心资料与密码管理

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 个人中心页面与导航 | PASS（静态+视觉夹具） | `pages/profile/profile.vue` 已注册；我的页入口受登录态保护；主页面复用帮助页导航规格。 |
| 头像、昵称、账号和密码 | PASS（静态+单测） | 保存资料时头像/昵称/账号均前端必填；未设置密码时密码框必填并随资料请求加密提交；`ProfileService` 使用当前 Sa-Token 用户；昵称/账号/密码均双端校验；已有账号不可修改；首次账号与密码同事务，唯一性由预检和现有 `uk_app_user_login_account` 保护。 |
| 密码立即更新和保存成功返回 | PASS（前端流程） | `page-flows.test.mjs` 覆盖密码确认即时 PUT、资料 PUT 成功后显示返回我的弹层。 |
| 头像 | PARTIAL | 新页复用 H5 上传与预览；微信小程序主动选择上传已实现，真实 MinIO 和微信开发者工具运行验收仍未执行；详见 2026-09-17 条目。 |
| 后端回归 | PASS | `server: mvn test`，34 tests，0 failures/errors/skipped。 |
| 前端回归、类型检查与双端构建 | PASS | 21 项 Node 测试、`pnpm run typecheck`、H5 和微信小程序构建均成功。 |
| 只读视觉验收 | PASS | 本机只读夹具 `/#/pages/profile/profile` 核对主页面和修改密码弹层；未提交写入。 |
| Schema/Flyway | PASS（范围核对） | 复用 `app_user` 既有字段和唯一索引，没有 Migration 变更。 |
| 真实登录态资料/密码写入、MinIO 上传、微信工具 | NOT_RUN | 未取得用于安全写入验证的真实会话，未将单测或夹具替代为真实环境证据。 |

## 2026-09-11 追加：头像对象 Key、校验与去重

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 用户头像引用 | PASS（静态） | V1 直接创建只保存对象 Key 的 `avatar_file_url`；不保存可变 MinIO URL 前缀。 |
| 上传内容校验和同图复用 | PASS（代码+单测） | 前端计算 SHA-256；后端核验实际对象大小、摘要、MIME/文件头；`AppFileServiceTest` 覆盖 READY 同摘要和无摘要历史当前头像均不插入新对象元数据。 |
| 后端、前端与双端构建 | PASS | `mvn test` 36/36、页面回归 23/23、类型检查和 H5/微信生产构建均执行成功；H5 选择器修复后已再次构建。 |
| H5 选择头像 | PASS（单元+构建） | 编译产物确认模板 file input 会被 uni-app 改写为文本输入；个人中心在点击手势中动态创建原生 file input，回归测试覆盖。 |
| Flyway/MySQL 与真实 MinIO | NOT_RUN | 未在目标环境查询 schema/history 或执行对象 PUT、回读和同图复用。 |
| H5 个人中心真实上传 | BLOCKED | 指定地址被无会话路由守卫重定向至登录页；没有可安全使用的登录态。 |

完整档案：[avatar-object-key-dedup](../10-iterations/2026/09/avatar-object-key-dedup/README.md)。

## 2026-09-10 追加：账户详情固定筛选与流水独立滚动

| 范围 | 证据 | 状态 |
| --- | --- | --- |
| 固定账户详情头部 | `app/src/prototype.scss`：`.account-page` 使用 `height:100vh`、`overflow:hidden`；导航和账户卡片 `flex-shrink:0` | PASS（静态核对） |
| 固定五项筛选按钮 | `app/src/pages/account/account.vue`：`.filter-row` 位于 `.account-record-list` 之前；筛选查询逻辑未改变 | PASS（静态核对） |
| 日期/笔数与流水独立滚动 | `.account-record-list` 包含日期分组、笔数和 `TransactionRow`，使用 `scroll-view scroll-y` | PASS（静态核对） |
| 日期分组标题吸顶 | `app/src/prototype.scss`：`.account-record-list .date-heading` 使用 `position:sticky;top:0;z-index:2` | PASS（静态核对） |
| 布局回归测试 | `node --test tests/account-layout.test.mjs tests/calendar-layout.test.mjs tests/page-flows.test.mjs tests/entry.test.mjs`，20/20 | PASS |
| 前端类型检查 | `app`: `pnpm run typecheck` exit 0 | PASS |
| H5 生产构建 | 临时注入本地 API 地址后 `pnpm run build:h5` 输出 `DONE Build complete.` | PASS |
| 独立只读运行时滚动 | 页面 `scrollTop=0`；资金账户流水滚动节点 `scrollTop=47.33`，账户卡片和筛选按钮未移动 | PASS |
| PNG 截图证据 | 本次未生成可提交截图文件 | NOT_RUN |
| 微信开发者工具人工验收 | 本次未执行 | NOT_RUN |
## 2026-09-13 追加：H5 已登录默认入口回首页

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 已恢复会话的登录/注册入口 | PASS（路由单测） | `auth-guard.test.mjs` 5/5 通过，覆盖根路径、登录页和注册页的首页分流；类型检查与 H5 生产构建均 exit 0。 |
| 业务页与协议页路由保留 | PASS（路由单测） | 测试确认首页与隐私协议页不被首页分流，继续保留原 hash 路由。 |
| 真实 H5 关闭后重新打开 | NOT_RUN | 需要有效 H5 会话及浏览器操作证据。 |

完整档案：[h5-authenticated-entry-home](../10-iterations/2026/09/h5-authenticated-entry-home/README.md)。

## 2026-09-16：全局 UI 与 H5/微信小程序跨端适配优化

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 全局布局静态回归 | PASS | `app/tests/responsive-layout.test.mjs` 纳入全量 Node 回归，共 53/53；覆盖认证滚动、按钮居中、弹层安全区/滚动、核心 `scroll-view` 结构和新增记账顶部控件 |
| 前端业务回归 | PASS | `cd app; pnpm exec node --test tests/*.test.mjs`，53/53 |
| TypeScript 类型检查 | PASS | `cd app; pnpm run typecheck`，exit 0 |
| Lint | BLOCKED | `pnpm run lint` 返回 `ERR_PNPM_NO_SCRIPT`，项目当前无 lint script |
| H5 生产构建 | PASS | 临时 `VITE_API_BASE_URL=http://127.0.0.1:8080` 后 `pnpm run build:h5` 输出 `DONE Build complete.` |
| 微信小程序生产构建 | PASS | 同一临时 API 地址下 `pnpm run build:mp-weixin` 输出 `DONE Build complete.`；仅表示产物可生成 |
| H5 浏览器页面/交互 | PARTIAL | 本机 H5 开发服务中认证/注册/协议页正常显示，密码显隐可点击，协议长内容可滚动；当前视口 771×1272，未覆盖窄屏设备、真实登录账务和全部数据弹层 |
| H5 横向溢出 | PASS（当前浏览器） | `innerWidth=771`、`scrollWidth=771`、`clientWidth=771` |
| 微信开发者工具人工验收 | BLOCKED / NOT_RUN | 已确认 `D:\software\微信web开发者工具\微信开发者工具.exe` 存在，但当前 UI 自动化面未暴露可控制的原生窗口，未导入 `dist/build/mp-weixin` |
| API、业务、数据库影响 | PASS（范围核对） | 仅修改共享 SCSS、记账页布局结构、布局回归测试和迭代文档；接口地址/参数/请求方式/返回结构、方法名称和业务逻辑未改 |

完整档案：[global-ui-cross-platform-optimization](../10-iterations/2026/09/global-ui-cross-platform-optimization/README.md)。

## 2026-09-17：新增记账页微信小程序顶部控件

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 顶部导航移出滚动层 | PASS（静态） | `app/src/pages/entry/entry.vue` 中 `screen-nav` 位于 `.entry-content` 之前。 |
| 小程序胶囊区域避让与类型按钮约束 | PASS（静态+产物） | `app/src/prototype.scss` 使用 `MP-WEIXIN` 条件编译预留 44px，并锁定类型按钮尺寸/行高；`app/dist/build/mp-weixin/app.wxss` 已包含对应规则。 |
| 前端回归、类型检查、H5/微信小程序构建 | PASS | 53/53、`pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin`。 |
| H5/微信真实页面画面与点击 | BLOCKED / NOT_RUN | 本次未取得真实登录态；微信开发者工具原生窗口当前不可控，构建和静态产物不能替代页面验收。 |

## 2026-09-17：微信小程序日历选中日期可见性

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 日历日期格跨端节点 | PASS | 日期格和日期数字由原生 `button`/`text` 改为 `view`，小程序 WXML 静态核对通过。 |
| 选中态样式 | PASS（静态） | 小程序 WXSS 使用 `#49ad9c !important`、`background-color` 和白色文字，避免 CSS 变量/层叠回退为白色。 |
| 前端回归 | PASS | `node --test tests/*.test.mjs`，53/53。 |
| 类型检查与 H5/微信小程序构建 | PASS | `pnpm typecheck`、`pnpm build:h5`、`pnpm build:mp-weixin` 均成功。 |
| 微信开发者工具真实画面 | BLOCKED / NOT_RUN | 本次未导入产物并点击日历；构建和静态产物不能替代真实小程序画面验收。 |

完整档案：[calendar-mini-selected-state](../10-iterations/2026/09/calendar-mini-selected-state/README.md)。

## 2026-09-17：微信小程序主题色跨端兼容

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 主题色跨端声明 | PASS | `app/src/prototype.scss`、`app/src/styles.scss` 和 `PageHeader.vue` 中主题色引用改为当前色板对应的明确十六进制颜色，保留主题色定义和 H5 视觉值 |
| 四个核心页面与复用控件 | PASS（静态） | 首页、日历、资产、我的、底部导航、页头、弹层、表单和记账键盘均由共享样式覆盖 |
| 前端回归 | PASS | `cd app; pnpm exec node --test tests/*.test.mjs`，54/54 |
| TypeScript | PASS | `cd app; pnpm run typecheck`，exit 0 |
| H5/微信小程序构建 | PASS | 临时本地 API 地址下两个生产构建均输出 `DONE Build complete.` |
| 微信小程序 WXSS 产物 | PASS（静态） | `app/dist/build/mp-weixin/app.wxss` 未发现主题色 `var(--...)` 引用；核心页面和导航规则包含明确颜色值 |
| `git diff --check` | PASS | 无空白错误 |
| 微信开发者工具真实画面 | BLOCKED / NOT_RUN | 当前 UI 自动化面未暴露可控制的原生窗口，不能以构建代替真实页面验收 |
| API、后端、数据库 | PASS（范围核对） | 本次仅改前端颜色声明和静态回归，未修改接口、业务、数据库 |

完整档案：[mini-color-theme-compatibility](../10-iterations/2026/09/mini-color-theme-compatibility/README.md)。

## 2026-09-17：新增记账退出不提示放弃修改

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 新增态退出 | PASS | `entry.vue` 仅在编辑态比较未保存快照；`page-flows.test.mjs` 覆盖输入金额、切换为收入后退出不打开确认弹层。 |
| 编辑态退出保护 | PASS | 真实编辑路由回填后修改备注并退出，仍打开自定义“放弃修改”弹层。 |
| 前端回归、类型检查和双端构建 | PASS | Node 回归 55/55、`pnpm run typecheck`、临时本地 API 地址下 H5/微信小程序生产构建均完成。 |
| 真实 H5/微信页面退出操作 | NOT_RUN | 本次未取得真实登录态；构建和静态回归不能替代页面运行验收。 |

完整档案：[transaction-create-exit-no-discard](../10-iterations/2026/09/transaction-create-exit-no-discard/README.md)。

## 2026-09-20：新增与编辑记账页 H5 手机滚动边界

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| H5 flex 滚动边界 | PASS（静态） | H5 条件区明确设置 `.entry-page` 动态视口高度，以及 `.entry-content` `flex:1 1 0`、`height:0`、`min-height:0`、`overflow-y:auto` 和 iOS 惯性滚动；数字键盘继续固定。 |
| 布局回归 | PASS | `pnpm exec node --test tests/responsive-layout.test.mjs`，9/9。 |
| TypeScript 与 H5 构建 | PASS | `pnpm run typecheck`、`pnpm run build:h5` 均成功。 |
| 微信小程序构建 | PASS（产物） | `pnpm run build:mp-weixin` 成功；H5 条件样式不代表真实小程序运行验收。 |
| 全量前端回归 | PARTIAL | 53 PASS、3 FAIL；失败为既有测试夹具缺少 `uni.vibrateShort`，不涉及本次样式改动。 |
| H5 手机运行时 | PARTIAL | 只读 390×844 夹具确认主体可滚动尺寸大于可视高度；真实登录账务和 iOS Safari 触摸滑动未完成。 |
| 微信开发者工具/真机 | NOT_RUN | 未导入产物操作真实页面。 |

完整档案：[h5-entry-page-scroll](../10-iterations/2026/09/h5-entry-page-scroll/README.md)。

## 2026-09-20：全局按钮与可点击控件轻触反馈

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 两端共享按压样式 | PASS | prototype.scss 覆盖按钮、role=button、switch、picker、链接和资产排序操作；新增静态回归通过。 |
| H5 轻触振动代码与产物 | PASS（代码/产物） | App 捕获 pointerdown 并调用 navigator.vibrate(8)；浏览器支持情况需设备确认。 |
| 微信轻振动代码与产物 | PASS（代码/产物） | 各页面 WXML 根节点包含 capture-bind:touchstart，构建 JS 包含 uni.vibrateShort。 |
| 前端 Node 回归 | PASS | pnpm exec node --test tests/*.test.mjs，60/60。 |
| TypeScript | PASS | pnpm run typecheck。 |
| H5/微信小程序生产构建 | PASS | pnpm run build:h5、pnpm run build:mp-weixin。 |
| H5 移动浏览器实际点击/振动 | NOT_RUN | 未取得真实移动浏览器登录态并操作页面。 |
| 微信开发者工具/真机实际点击/振动 | NOT_RUN | 未导入产物进行真实页面和物理振动验收。 |

完整档案：[tap-feedback](../10-iterations/2026/09/tap-feedback/README.md)。

## 2026-09-28：移除全局点击振动并保留金额键盘振动

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 普通按钮与可点击控件 | PASS（代码/静态） | H5 全局 pointer 监听、页面级小程序触摸捕获及无效标记已移除；共享 CSS 按压缩放保持。 |
| 记账金额键盘振动 | PASS（代码/构建产物静态） | H5/微信振动 API 仅在计算器专用模块，由键盘按键触摸触发；禁用按键跳过。 |
| 前端 Node 回归 | PASS | 76/76。 |
| TypeScript | PASS | `pnpm run typecheck`。 |
| H5/微信小程序生产构建 | PASS（仅构建） | `pnpm run build:h5`、`pnpm run build:mp-weixin`。 |
| H5 移动浏览器/微信开发者工具或真机实际振动 | NOT_RUN | 未执行设备运行态触摸验收。 |

详见 `docs/10-iterations/2026/09/global-click-vibration-remove/`。

## 2026-09-20：微信小程序转发

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 统一转发标题与入口 | PASS（静态+产物） | `wechatShare.ts` 返回固定标题 `哈记账｜简单记账，安心生活` 和 `/pages/index/index`，微信产物包含 `onShareAppMessage` 注册。 |
| 隐私边界 | PASS（静态） | 不把当前页面路径、账单 ID、金额、账户名、用户 ID 或查询参数放入转发参数。 |
| 全页面覆盖 | PASS（静态+产物） | `pages.json` 全部 14 个页面均注册；转发专测动态读取页面清单，微信产物 14/14 页面引用统一模块。 |
| 转发专测 | PASS | `pnpm exec node --test tests/wechat-share.test.mjs`，15/15。 |
| H5/微信小程序生产构建 | PASS | `pnpm run build:h5`、`pnpm run build:mp-weixin`。 |
| Git 空白检查 | PASS | `git diff --check` 无 whitespace error；仅有工作区既有 CRLF→LF warning。 |
| 全量前端回归 | PARTIAL | 75/77；2 项为工作区既有 mine 模板断言与 tap-feedback 标记不匹配。 |
| TypeScript | PASS | `pnpm run typecheck`，`vue-tsc --noEmit` exit 0。 |
| Lint | BLOCKED | `pnpm run lint` 返回 `ERR_PNPM_NO_SCRIPT`，项目未配置 lint script。 |
| 微信开发者工具/真机实际转发 | NOT_RUN | 需导入 `app/dist/build/mp-weixin` 后从右上角菜单实际转发；构建产物不能替代运行验收。 |

完整档案：[wechat-mini-share](../10-iterations/2026/09/wechat-mini-share/README.md)。

## 2026-09-20：微信小程序个人中心密码加密兼容

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| RSA-OAEP 互操作 | PASS | 新增专测 2/2；小程序兼容路径使用 SHA-256、MGF1-SHA-256 和 32 字节安全随机种子，生成的 Base64 密文可由 Node 服务端同规格私钥解密并还原中文密码。 |
| 弱随机数降级防护 | PASS | `wx.getRandomValues` 失败时测试确认直接拒绝，不使用 `Math.random`。 |
| TypeScript 与双端构建 | PASS | `pnpm run typecheck`、`pnpm run build:mp-weixin`、`pnpm run build:h5` 均成功。 |
| 构建产物调用链 | PASS（静态） | 小程序产物由 `passwordCrypto.js` 静态调用 `passwordCryptoMp.js`；H5 产物不包含 node-forge，实现未污染 H5 加密路径。 |
| 后端回归 | PASS | `mvn test`，53/53；后端接口和解密实现未修改。 |
| 全量前端回归 | PARTIAL | 75/77；2 项为当前 mine 模板与既有断言不匹配，与本次密码加密文件无关。 |
| Lint | BLOCKED | `app/package.json` 未配置 lint script。 |
| 微信开发者工具/真机设置密码 | NOT_RUN | 尚未导入产物，以真实登录态分别执行首次设置密码和修改密码；构建与算法互操作测试不能替代运行验收。 |
| DEV API、数据库密码落库 | NOT_RUN | 未连接真实 DEV 会话和数据库执行资料保存或改密，不宣称 BCrypt 落库闭环。 |

完整档案：[wechat-mini-password-encryption](../10-iterations/2026/09/wechat-mini-password-encryption/README.md)。


## 2026-09-27：本地 dev 凭证配置隔离

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 跟踪配置凭证隔离 | PASS（静态） | dev Profile 将数据库、Redis、MinIO 等连接凭证改为环境变量/本地覆盖；本机配置文件由 `.gitignore` 忽略。 |
| 本地模板 | PASS（静态） | `server/application-dev.local.example.yml` 仅含占位符，并记录复制路径。 |
| Maven 测试 | BLOCKED | `mvn test -B -Dstyle.color=never` 编译阶段因当前 JDK 17.0.3 不支持发行版本 25 而失败；测试用例未运行。 |
| 应用启动及基础设施连接 | NOT_RUN | 本轮未启动 Spring Boot，也未连接 MySQL、Redis 或 MinIO。 |

## 2026-09-28：独立物品管理

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 物品独立域/生命周期/权限/幂等/成本单测 | PASS | 11项新后端单测；购买当天、闰日、零元、盈利、退役冻结、删除审计和重试。 |
| 真实DEV HTTP与数据库闭环 | PASS | V6已执行；Flyway/information_schema/Entity 22列一致；真实RSA登录、6并发重复创建、跨用户拒绝、退役/删除与记账零影响。隔离合成数据已清理。 |
| 前端回归/类型/双端构建 | PASS | 82/82、vue-tsc、H5及mp-weixin成功。 |
| H5只读视觉 | PASS | 320/375/414无横向溢出；列表、折线、表单失败保留和确认弹层；evidence中的PNG和JSON。 |
| 后端打包 | PASS | Java25 -DskipTests package；仅打包证据。 |
| 完整后端回归 | FAIL | 65项中63通过、1旧LoggingProfileConfigTest日志目录断言失败、1真实DEV测试默认跳过。真实DEV测试已显式另跑通过。 |
| 真实H5添加/退役 | PASS | 正式H5构建在隔离DEV会话下，从页面添加399.99元物品并以100元售价退役，详情成本299.99元、汇总归零及退役条目刷新；dev-ui.json与真实截图。临时服务/合成数据已清理。 |
| 微信工具/真机、真实H5删除按钮提交 | NOT_RUN | 微信仅构建；删除API与弹层取消已验证，真实页面删除未提交。 |
| 整体客户端闭环 | PARTIAL | 剩余微信工具/真机、真实H5删除按钮提交与旧日志测试问题。无本轮外部BLOCKED。 |

详见 [item-lifecycle](../10-iterations/2026/09/item-lifecycle/README.md)。

## 2026-09-28：微信小程序启动白屏

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 启动白屏 | PASS（开发者工具） | 原 `app.js` 的 `crypto` 读取异常及页面未注册已复现；修复并重启开发构建后，在微信开发者工具 2.02.2608070 模拟器中重新加载两次，首页内容可见。 |
| 密码加密协议 | PASS（测试） | RSA-OAEP/SHA-256 互操作与安全随机数失败拒绝测试 2/2。 |
| 前端回归、类型与构建 | PASS | 82/82、`pnpm run typecheck`、H5/微信生产构建和 `git diff --check`。 |
| 真实密码提交、真机 | NOT_RUN | 未使用真实凭证设置/修改密码，也未在手机预览。 |

详见 [wechat-mini-startup-crypto](../10-iterations/2026/09/wechat-mini-startup-crypto/README.md)。

## 2026-09-28：物品清单排序

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 列表排序规则 | PASS（静态） | Mapper 查询先按 ACTIVE/RETIRED 状态优先级排序，再按购买日期、ID倒序；筛选和分页复用同一排序结果。 |
| API 契约与迭代记录 | PASS（静态） | 已同步物品 API 文档及本迭代档案。 |
| 自动化测试、类型检查与构建 | NOT_RUN | 本次未执行。 |
| DEV API/页面运行验收 | NOT_RUN | 本次未执行。 |

详见 [item-list-order](../10-iterations/2026/09/item-list-order/README.md)。

## 2026-09-28：物品详情资料编辑

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 名称、购买价格、购买日期编辑与详情成本重算 | PASS（静态） | 详情弹窗及 `PUT /api/app/items/{id}` 实现；保留服役/退役字段。 |
| 当前用户归属、幂等与日期校验 | PASS（静态） | Service 锁用户和物品，V7 关系表保留请求键/摘要；实际并发和数据库执行未验证。 |
| 类型检查与双端构建 | PASS | `pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin` 均成功。 |
| Java 25 后端打包 | PASS（跳过测试） | `mvn -q -f server/pom.xml -DskipTests package` 成功；未运行测试。 |
| Flyway、DEV API、H5/微信运行验收 | NOT_RUN | V7 未在本轮真实数据库执行；未运行客户端页面。 |

详见 [item-profile-edit](../10-iterations/2026/09/item-profile-edit/README.md)。

## 2026-09-29：物品日期弹窗年份选择（历史；显示范围见下节）

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 物品日期范围与年份选择 | PASS（静态/测试） | 前端、后端和 API 文档统一为 2000-01-01 至当天；年份栏是 2000 年起的普通列表，通过透明首尾留白保证当前年份可居中，没有悬浮快捷项或虚拟窗口。物品回归测试 5/5。 |
| 前端回归 | PASS | `node --test tests/*.test.mjs`：83/83。 |
| 类型检查及双端构建 | PASS | `pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin` 均成功。 |
| 后端日期边界测试 | PASS | Java 25 下 `ItemServiceTest` 定向测试退出码 0，含 1999-12-31 拒绝断言。 |
| 浏览器视觉检查 | PARTIAL | 普通年份列表、无悬浮按钮已观察；曾发现末尾高亮到 2024，代码已修正居中空间，修改后浏览器交互超时，未能重新复核。 |
| 浏览器实际点选 2026 | NOT_RUN | 自动化点击调用超时；列表可见性有证据，但选择结果未确认。 |
| 真机/开发者工具手动交互 | NOT_RUN | 微信开发者工具/真机尚未手动点选验收。 |

详见 [item-date-picker-year](../10-iterations/2026/09/item-date-picker-year/README.md)。

## 2026-09-29：共用日期弹窗滚动与年份范围

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 月/日边界选择不跳回 | PASS（自动化回归） | 修复前几何测试 0/2：9 月读成 7 月、1 日读成 3 日；统一首尾留白后 4/4，通过年份及时间列边界。 |
| 年份 2000–2099、物品保存上限当天 | PASS（组件测试/静态） | 共用组件完整展示 100 个年份；2099 可滚动，物品传入当天上限时确认不提交未来日期；原有前后端保存校验保持不变。 |
| H5 初始购买日期与实际点选 | PASS（当前浏览器） | Chrome 画面和 DOM 显示 2026 年、9 月、29 日居中；本机窗口点选 8 月、27 日后高亮保持，确定回写表单 2026-08-27，未提交物品，随后恢复默认值。 |
| 前端回归、类型和构建 | PASS | `node --test tests/*.test.mjs` 87/87、`pnpm run typecheck`、H5/微信小程序构建成功。 |
| H5 拖动与未来日期提示 | PASS（当前浏览器） | 实际拖动月份列至 12 月，`scrollTop=528` 且高亮未跳回；点击确定提示超出当天范围，未回写表单。 |
| 2099 年实际滚动与确认 | PASS（当前浏览器） | 年份列拖至末端高亮 2099 年、`scrollTop=4752`；点击确定提示超过当天上限，未回写表单。 |
| 微信开发者工具/真机 | NOT_RUN | 小程序仅构建，未做触摸验收。 |

详见 [date-picker-scroll-stability](../10-iterations/2026/09/date-picker-scroll-stability/README.md)。

## 2026-09-28：底部导航前三项图标放大

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 首页、日历、资产图标尺寸 | PASS（静态） | 三个图标使用与“我的”相同的 `scale(1.6)`；“物品”“我的”原样保留。 |
| H5/微信页面视觉复核 | NOT_RUN | 本次未运行页面或截图复核。 |

## 2026-09-28：底部导航五项图标尺寸统一

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 五项图标视觉尺寸和位置 | PASS（H5） | 浏览器反馈首版首页、日历偏小且物品偏大后，分别调整首页 24px、日历 27px、资产/我的 23px、物品描边框 14×15px；再按截图测量将首页、日历字形上移 2px，五项轮廓纵向中心均约在 30px。局部截图 `app/tests/evidence/bottom-nav-icons-20260928.jpg`。 |
| 前端类型检查与双端构建 | PASS | `pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin` 均成功。 |
| 微信开发者工具/真机视觉 | NOT_RUN | 本次未打开微信小程序页面核对图标。 |

详见 [bottom-nav-icon-size-unification](../10-iterations/2026/09/bottom-nav-icon-size-unification/README.md)。

## 2026-09-29：物品清单退役行底色

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 退役行灰底、在役行白底 | PASS（静态） | `items.vue` 仅在 `status === 'RETIRED'` 时添加行类，`prototype.scss` 灰底为 `#f1f3f2`。 |
| 类型检查与双端构建 | PASS | `pnpm run typecheck`、`pnpm run build:h5`、`pnpm run build:mp-weixin` 均退出码 0；两端构建产物含状态类和样式。 |
| H5/微信真实页面视觉 | NOT_RUN | 尚未打开带退役物品的页面验证实际渲染。 |

详见 [item-retired-row-background](../10-iterations/2026/09/item-retired-row-background/README.md)。

## 2026-09-29：H5 与微信小程序页面高度适配复查

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| H5 五个主页面 | PASS（Chrome 运行画面） | 已登录本地开发页，320×568、375×667、390×844、430×932 与 667×375 逐页读取视口/文档宽度；首页、日历、资产、物品、我的均无横向溢出。日历矮屏记录区可滚动到达。 |
| 微信五个主页面 | PASS（开发者工具模拟器画面） | 2.02.2608070 中 iPhone 5 与 iPhone 15 Pro Max 浏览首页、日历、资产、物品、我的；公共品牌页头避开胶囊。资产当前为空数据；日历长列表触摸未验。 |
| 次级页面与弹窗 | PARTIAL | H5 记账、个人中心、帮助、物品详情及小程序 iPhone 5 对应页面已看画面；小程序新增物品弹窗打开并取消。横屏 H5 记账金额和四行键盘可见。未覆盖全部有数据账户/账单详情、系统键盘弹起和所有弹窗。 |
| 前端回归与类型 | PASS | `pnpm exec node --test tests/*.test.mjs` 87/87；`pnpm run typecheck` exit 0。 |
| H5/微信生产构建 | PASS（仅构建） | 最终 CSS 修改后复跑 `pnpm run build:h5` 与 `pnpm run build:mp-weixin`，均输出 `DONE Build complete.`；`git diff --check` exit 0。 |
| 真机及业务写入 | NOT_RUN | 微信真机、iOS Safari 触摸滑动及实际保存/修改/删除未执行；本轮只改样式与公共页头属性。 |

详见 [responsive-pages-followup](../10-iterations/2026/09/responsive-pages-followup/README.md)。

## 2026-09-30：待办清单

| 范围 | 状态 | 证据/限制 |
| --- | --- | --- |
| 独立待办 V10 数据库 | PASS | DEV Flyway 升至 V10；五表 `utf8mb4_general_ci`/中文注释，两张业务 Entity 列集合与 `information_schema` 一致；合成数据清理。 |
| 后端 API 生命周期、权限、幂等 | PASS | 双合成用户真实 HTTP：创建/重试、完成后下一重复项、编辑同锚点不重现已完成日期、历史快照、删除及跨用户拒绝。 |
| 每次消息记录 | PASS（存储/API/模拟发送） | V10 尝试表记录渠道、实际标题/正文、结果、时间；模拟发送单测与真实 DB/API 读取验证。 |
| 前端类型与双端构建 | PASS | `typecheck`、H5/微信生产构建均退出码 0。 |
| 独立新增/编辑页与详情权限 | PASS | H5 和微信模拟器实际新建、编辑、未保存提示及保存后刷新；H5 硬刷新编辑页回填并修正无上一清单页时的返回；DEV HTTP 本人/他人/已完成详情断言通过。 |
| 待办操作按钮内容居中 | PASS（本次视口） | H5 卡片操作按钮和编辑页日期/底部按钮实际几何偏差 0–1 px；微信模拟器目视复查新增、卡片完成/修改/删除与底部按钮；统计卡保持原布局。 |
| 全后端回归 | FAIL | 78 项中 1 个既有日志目录断言失败；待办清单定向测试及 DEV 集成测试通过。 |
| H5 实际 UI | PASS | Chrome 实测每隔两月新增、完成后下一次、规则编辑、历史快照与两类删除。 |
| 微信开发者工具模拟器 | PARTIAL | 入口、一次性新增、完成、计数与删除 PASS；原生重复选值后的持久化尚缺独立证据。 |
| 微信真机 | NOT_RUN | 本次只测开发者工具模拟器。 |
| 外部通知实际送达 | BLOCKED | 无真实 Bark/pushplus Key 和接收设备验证。 |

详见 [待办清单迭代](../10-iterations/2026/09/ha-todo/README.md)及[客户端测试报告](../10-iterations/2026/09/ha-todo/11-client-test-report.md)。

## 2026-09-30｜验证后同步与自动提交规范

| 检查 | 状态 | 证据与范围 |
| --- | --- | --- |
| 长期提交流程及中文格式 | PASS（文档） | AGENTS.md 明确测试、同步、解冲突、复验与自动本地提交；README、文档中心及测试规范同步。 |
| 本地链接与空白检查 | PASS | Python 核对修改文件本地 Markdown 链接及规则入口；`git diff --check` 退出 0。 |
| 远端同步 | PASS | 当前 main 的 upstream 为 origin/main；修改前及验证后 `git pull --ff-only` 均返回 Already up to date。 |
| 本次真实冲突处理 | NOT_RUN | 本次没有产生冲突；仅制定后续处理与复验规则。 |

本次仅修改规范，不涉及业务代码；后端测试、前端构建、数据库及设备验收不适用。

## 2026-09-30 追加：自动提交包含推送

用户补充长期授权：验证、远端同步、冲突处理与复验通过后，自动提交并推送到当前分支 upstream，无需再次确认。AGENTS.md、项目 README、文档中心和测试规范同步更新；禁止强制推送，推送拒绝时重新同步复验，失败必须如实报告并保留本地提交。

本次为纯文档更新（database / api / backend / frontend 无变更），检查内容、链接与 Git 空白；实际同步及提交、推送结果以 Git 命令与交付报告为准，不据规则文字推断已推送。回滚可 revert 本次规范提交并正常推送。

## 2026-09-30｜本地后端端口 9898

PASS：开发后端默认端口及前端 development API 改为 9898；H5 仍为 5180，正式配置无差异。Java 25 打包、DEV 启动、认证公开接口 HTTP 200 与 localhost:5180 跨域预检通过。未进行业务写入；业务全量回归不适用。详情见 docs/10-iterations/2026/09/local-backend-port-9898/README.md。

## 2026-09-30｜物品长期日均成本走势

PASS：物品与坐标定向回归 9/9、前端类型检查、H5/微信生产构建。PASS（只读 H5 夹具）：375px 在役及退役负值曲线、跨年日期；320px 无横向溢出。PARTIAL：示例视觉证据不证明真实登录态。NOT_RUN：微信模拟器与真机视觉。无数据库、后端和业务金额变更。详见 [迭代与截图](../10-iterations/2026/09/item-cost-chart-scale/README.md)。

## 2026-09-30｜待办自定义重复

| 项目 | 状态 | 证据与边界 |
| --- | --- | --- |
| 三模式规则、V11与真实DEV HTTP | PASS | 定向13项；完成后起算、固定序列耗尽、历史快照、幂等与归属；information_schema与Entity一致 |
| 前端回归、类型与双端构建 | PASS | 39项前端回归；typecheck、H5/微信生产构建与Java25打包退出0 |
| H5与微信重复表单交互 | PASS（已测范围） | 模式切换、月内多选与月末、固定日翻月/多选；旧预设下拉已移除 |
| 两端真实用户完整写入链路 | PARTIAL | 表单、前端保存回归、真实HTTP分层验证，未完成同一真实客户端写入全链路 |
| 真机/全尺寸/实际通知送达 | NOT_RUN / BLOCKED | 不纳入本次规则适配门禁，不改变既有外部验收边界 |

本轮[完整证据](../10-iterations/2026/09/todo-custom-repeat/README.md)。仅据本次定向证据更新本项，既有项目全量验收状态保持原记录。

## 2026-09-30｜待办表单反馈优化

落实八项反馈：标题/计划时间/重复必填星号，重复移除开关且默认按时间每1天，68px居中间隔输入，新建默认提醒开启，备注“选填”无括号，新建直接返回，编辑变更确认复用系统居中按钮，清单隐藏发送记录而数据库审计保留。PASS：41项前端回归、类型及H5/微信构建、实际H5/微信模拟器默认值与返回/确认交互。无数据库/API/后端变更，本轮未启动额外9898服务。真实用户保存与微信真机/全尺寸NOT_RUN（补充验收），外部送达仍BLOCKED。详情见[完整迭代](../10-iterations/2026/09/todo-form-polish/README.md)。

## 2026-09-30｜待办列表与详情整改

PASS：47项前端定向回归、类型检查、H5/微信生产构建；Java25待办13项测试（无跳过，包含真实DEV HTTP+DB权限/历史详情/删除校验）与打包。PASS（H5隔离夹具）：375px圆圈中心偏差0px、暖黄期限与提醒角标、点击内容详情/修改规则/取消返回、圆圈完成刷新与历史详情仅删除、确认删除返回；320/414/812横屏无横向溢出。PASS（微信已测）：我的勾形、待完成/已完成列表、待完成详情与返回。PARTIAL：微信完成历史详情在9898旧服务报错，新接口已通过真实DEV随机端口HTTP验证，但9898未重启，模拟器未复测新接口。NOT_RUN（补充）：微信真机与真实用户完成/删除点击写入；真实用户数据未修改。外部通知送达仍BLOCKED（既有边界）。数据库无迁移。详见[迭代和截图](../10-iterations/2026/09/todo-list-detail/README.md)。

## 2026-09-30｜待办提醒正文前缀与本地诊断

- PASS：Bark/pushplus 正文增加「哈记账： 」；Java 25 定向回归 14 项无失败/错误/跳过，验证 sender 正文与审计快照一致；后端打包通过。无数据库/接口字段/前端变更，前端构建不适用。
- PASS（前缀修改前诊断）：用户授权在本人 DEV 账号创建单次提醒，后台自动扫描并向 pushplus 发送，平台返回受理；此前 23:20 待办在 22:20 已完成，被扫描排除。
- FAIL（外部配置）：Bark 自动请求 HTTP 400，纠正前四次尝试失败；官方只读注册查询返回无法按当前保存值获取设备 Token。保存值为 64 位十六进制，用户确认误填设备 Token，需在通知中心改填 Bark 推送 Key；不回显敏感值。
- NOT_RUN（补充）：手机送达确认与新前缀终端验收；现有 9898 JVM 未重启，新代码需重启本地后端加载。此项不作为已送达证据。

详见 [本次迭代](../10-iterations/2026/09/todo-reminder-prefix/README.md)。

2026-10-01 追加：用户授权后已将本人 DEV Bark 配置纠正为推送 Key，仍以 AES-GCM 加密保存并回读核对；官方只读注册查询 HTTP 200（PASS）。旧值失败记录保留。测试待办 Bark 待重试时间提前后，00:01:23 平台受理，投递为 SENT、最后一次尝试为 ACCEPTED；Bark/pushplus 双渠道平台受理 PASS，手机送达仍待用户确认。

## 2026-10-01｜待办编辑返回失效详情修复

修改规则会替换未完成发生项，原编辑页保存后回旧详情触发“待办不存在，请刷新”。现改为成功回清单并刷新，取消仍回原详情。PASS：先复现失败再修复的实际页面脚本回归、49项前端定向测试、类型检查、H5/微信构建。PARTIAL：页面脚本+API/导航夹具覆盖，未替代真实客户端。NOT_RUN（补充）：真实用户保存、微信工具/真机写入和部署。无后端、Schema、权限或金额实现改动；Java/数据库结构与视觉布局验收不适用。本次必需验证无FAIL/BLOCKED。

详见 [本次迭代](../10-iterations/2026/10/todo-edit-return/README.md)。

## 2026-10-01｜新增页面跨端适配

PASS：108项前端回归、类型检查、H5/微信构建；H5通知中心/待办清单/新增与详情320/375/414及667×375布局无横向溢出；微信430与320模拟器已测清单/新增规则切换及窄屏详情固定底栏。PARTIAL：极限长文本、微信通知页运行及触摸键盘覆盖；NOT_RUN（补充）：真机、iOS Safari、真实保存与通知发送。无后端/数据库/API实现变化，不改写既有送达结论。证据、命令与回退见[本次迭代](../10-iterations/2026/10/new-pages-responsive/README.md)。

## 2026-10-01｜待办页头与通知中心对齐

待办清单、详情、编辑补齐公共20px页顶补偿参数，与通知中心按胶囊对齐。PASS：实际组件计算先复现top=80/预期60，再修复为60；110项回归、类型、H5/微信构建及diff检查。PARTIAL：修复后模拟器画面未核对；NOT_RUN（补充）：微信真机复验。无数据库/API/后端修改。详见[本次迭代](../10-iterations/2026/10/todo-navigation-alignment/README.md)。

## 2026-10-01｜我的页面资料刷新闪烁

| 范围 | 状态 | 证据/边界 |
| --- | --- | --- |
| 资料卡切回慢请求与头像刷新 | PASS | 实际Vue脚本和编译模板回归，修复前失败、修复后通过；8项定向覆盖头像有效期、更新/移除、失败及会话竞态。 |
| 全量前端/类型/双端构建 | PASS | 118/118、vue-tsc、H5/mp-weixin构建完成。 |
| 客户端完整验收 | PARTIAL | 页面脚本/模板+API隔离夹具，真实用户切换与微信工具/真机NOT_RUN（补充）；无后端、数据库、部署修改。 |

详见[迭代](../10-iterations/2026/10/mine-profile-refresh/README.md)。

## 2026-10-01｜首页/日历/资产/物品切回闪烁

| 范围 | 状态 | 证据与限制 |
| --- | --- | --- |
| 四页保留内容后台刷新 | PASS | 修复前慢请求模板快照均失败，修复后22项专项通过；空状态、失败、条件切换、会话与响应竞态覆盖。 |
| 全量前端、类型、双端构建 | PASS | 140/140、vue-tsc、H5与mp-weixin生产构建退出0。 |
| 客户端整体 | PARTIAL | 实际页面脚本/编译模板与API夹具，真实用户切换及微信工具/真机NOT_RUN（补充）；无数据库、后端、部署修改。 |

见[完整迭代](../10-iterations/2026/10/tab-background-refresh/README.md)。

## 2026-10-01｜帮助页移除版本文案

- requirement/design/frontend：按用户要求，将帮助页底部“哈记账 · v1.0”改为“哈记账”，同步移除分隔点，保留品牌图标和标语。
- database/api/backend：无变更，相关验证不适用。
- testing/commands：`node --test app/tests/*.test.mjs` 140/140 PASS；`pnpm --dir app run typecheck`、`pnpm --dir app run build:h5`、`pnpm --dir app run build:mp-weixin` 均退出0（PASS）。Python断言核对帮助页源码和微信构建WXML不含v1.0（PASS）。
- verification：上述源码、回归和构建检查PASS；真实客户端画面验收NOT_RUN（补充），无部署操作。
- rollback：将帮助页底部品牌文字恢复为原文案。

## 2026-10-01｜记账日期、滚动与键盘振动

PASS：145项全量回归、类型检查、H5/微信生产构建；本机 H5 新增/普通编辑/还款编辑触摸滚动，键盘固定；微信日期/时间选择二级与一级确认回填；实际 H5 按键振动探针 [15,15] 已恢复。修复 H5 禁滚监听误拦截、微信滚轮祖先拦截与一级弹窗 `.self` 误关、键盘 DOM 依赖。

PARTIAL：硬件震感和所有共享组件调用页；BLOCKED（补充）：本机没有连接可用 Android 真机，手机浏览器尚未确认，微信真机触摸/震感未验；NOT_RUN（补充）：部署、真实账单保存。无必需代码验证 FAIL；无数据库/API/后端变更。

见[完整迭代](../10-iterations/2026/10/entry-touch-interactions/README.md)。


## 2026-10-01｜物品日期点击误关表单

PASS：本机微信工具新增、编辑、退役日期打开、选择、确认回填，一级表单保留；H5生产只读夹具同三入口与背景/关闭按钮取消；146项回归、类型、双端构建及微信WXML事件边界。CenterModal的祖先背景 `.self` 在微信内部点击时误触发关闭，改为独立遮罩与内容兄弟节点，仅H5内容停止触摸冒泡。

PARTIAL：尚无微信手机真机触摸证据；NOT_RUN（补充）：真机、发布及真实物品保存；无数据/API/后端修改，测试草稿均取消。见[完整迭代](../10-iterations/2026/10/item-date-modal-click/README.md)。


## 2026-10-02｜新增与编辑记账跨端滚动

PASS：149项前端回归、类型、H5/微信生产构建、微信编译原生 scroll-view / 无主体 catchtouchmove / 无 disableScroll；工具主体滚轮与账户选择/取消。H5生产只读夹具覆盖4个视口及新增/支出/转账/还款编辑，上滑/回滑、备注可达与键盘固定（高屏无溢出时无需滚动）。

PARTIAL：代码修复完成；原 H5 本机仿真也能滑动，未复现全部手机浏览器触发条件。BLOCKED：无可操作真机，手机 Safari/Chrome 和微信手势验收未完成；真机验收状态保持 BLOCKED；用户在了解该限制后明确要求提交代码，本轮按当次指令提交并推送，不将真机状态改为 PASS。NOT_RUN：部署/发布与真实账单保存。见[本轮记录](../10-iterations/2026/10/entry-native-scroll/README.md)。


## 2026-10-02｜微信全局转发修复

PASS：实际uni-app原生分享生命周期初始化回归、全量130项测试、类型、H5/微信生产构建；微信工具首页/我的/帮助转发入口可用，首页与我的确认卡片标题和固定品牌图正确。工具回调间接注册未生成原生分享方法，改为全局mixin，自动覆盖全部页面；固定首页与品牌图避免携带个人数据与默认截图。H5不注册微信mixin。

PARTIAL：工具只手动抽查3页；NOT_RUN（补充）：真机发送、好友接收打开及线上发布版本。朋友圈当前页分享未开放；无数据库/API/后端变更，无上传发布操作。完整需求、设计、测试、命令、验证和回退见[本轮迭代](../10-iterations/2026/10/wechat-global-share/README.md)。


## 2026-10-02｜固定启动页分享文案图

PASS：用户确认的500×400文案PNG已接入全局分享，约17KB，无图标、插画、账单、余额或当前页面截图；微信工具实际分享框显示正确。132项回归、类型、H5/微信最终构建与打包图片一致性通过。页面加载时将固定图复制到微信本地文件目录，避免工具分享框代码包路径破图；复制失败也指定固定图片。

PARTIAL：工具抽查首页分享卡片。NOT_RUN（补充）：手机发送与接收、上传发布；没有消息发送或用户数据变更。无后端/数据库/API修改。见[本轮记录](../10-iterations/2026/10/wechat-welcome-card/README.md)。


## 2026-10-03｜微信记账备注输入

PASS：134项回归、类型、H5/微信构建、微信DEV编译及两套WXML/WXSS边界；微信工具AX操作新增备注输入保留弹窗、6/100计数、完成回填、重开和取消保留；页面函数覆盖新增空备注及编辑已有备注。备注内容祖先关闭与触摸拦截改为独立兄弟遮罩，内容定位在遮罩上方。

PARTIAL：工具AX未完整复现原始误关症状，根因由模板事件路径推断；真实编辑UI与手机键盘NOT_RUN（补充）。BLOCKED（补充）：原生坐标操作noWindowsAvailable、H5浏览器权限被拒绝。真实账单保存及发布NOT_RUN；后端/数据库/API无变更。详见[本轮迭代](../10-iterations/2026/10/entry-note-input/README.md)。


## 2026-10-03｜微信固定顶部导航

| 验证项 | 状态 | 证据及边界 |
|---|---|---|
| 类型、134项回归、H5/微信构建 | PASS | 执行命令见迭代 |
| 实际SFC滚动布局 | PASS | 四尺寸六配置共24组，正文滚动、顶栏不动、首段位置、返回和无横向溢出；微信胶囊几何为夹具 |
| 微信工具页面显示 | PARTIAL | 首页、我的、帮助页已观察新顶栏；滚动后未取得证据 |
| 微信手势及真机 | BLOCKED | 自动滚动/拖动窗口连接失败，用户随后切换工具；无可操作真机 |
| 自动提交、推送 | BLOCKED | 必需平台滚动验收未完成，遵守AGENTS.md门禁 |
| 发布部署 | NOT_RUN | 未执行 |

[完整记录](../10-iterations/2026/10/wechat-fixed-navigation/README.md)。


## 2026-10-03｜日历主体整体滚动

PASS：134项前端回归、类型检查、H5/微信生产构建、微信WXML唯一原生scroll-view且无catchtouchmove。H5生产只读夹具320×568、375×667、430×932、667×375触摸上滑，月历随主体移动，标题和底栏固定，第12笔完整可见且距底栏25px；五行/六行月历、日期选择、空态、失败重试及月份弹窗通过。取消账单独立高度与740px分支。

PARTIAL：微信生产产物已验证。BLOCKED：微信工具原生窗口操作返回noWindowsAvailable，AX操作后截图与焦点状态未能证明实际滚动；必需微信平台滚动验收未完成，按AGENTS.md暂不提交/推送。NOT_RUN（补充）：手机微信/iOS Safari、部署与发布；无数据库/API/后端及真实账务写入。见[完整迭代](../10-iterations/2026/10/calendar-content-scroll/README.md)。

2026-10-03 电脑控制复测：实际点击进入我的/帮助页；重绑进程、Raise及重置会话后，滚轮仍报noWindowsAvailable，键盘输入无可观察效果。实际微信滚动验收继续BLOCKED，未提交推送。


## 2026-10-03｜用户明确要求提交当前改动

用户本次明确要求“帮我提交代码”，将微信顶部导航固定与日历主体滚动一并纳入提交范围；此前“暂不自动提交”的记录保留为历史状态，本次按明确提交指令执行。微信实际手势验收仍为 BLOCKED，未据此宣称平台运行验收完成。

提交前复验 PASS：`node --test app/tests/*.test.mjs`（134/134）、`pnpm --dir app run typecheck`、`pnpm --dir app run build:h5`、`pnpm --dir app run build:mp-weixin`；设置本机运行库和 Chrome 路径后执行 `node app/tests/fixed-navigation-browser.cjs`（24/24）与 `node app/tests/calendar-scroll-browser.cjs`（4/4视口）。微信生产 WXML 检查：唯一 scroll-view、无 catchtouchmove。浏览器证据使用只读夹具，无真实账务写入；无后端、数据库或 API 变更，未部署或发布。

同步检查 PASS：包含未跟踪文件的 stash 安全备份后，`git pull --ff-only` 返回 Already up to date；恢复后16个文件 SHA-256 全部一致，确认无代码或依赖变化后删除本次 stash。构建与浏览器运行证据对应同一份代码；同步后再次检查回归、类型和差异。


## 2026-10-03｜微信统一10px间距

PASS：类型、134项回归、双端构建；本机实际组件64组布局（真实调用参数/四尺寸/两种安全区），10px间距、滚动、返回与无溢出；微信工具首页/资产初始画面抽查。PARTIAL：其余页面未手动逐页抽查，账户详情已有实际参数布局证据；真机及发布NOT_RUN（补充）。无必需FAIL/BLOCKED。详见[记录](../10-iterations/2026/10/wechat-navigation-spacing/README.md)。

## 2026-10-03｜滚动后导航大空隙修复

PASS：移除共享导航一次性异步坐标补偿，以同一CSS安全区抵消页面padding；修复前安全区变化时多出29px的失败用例，修复后104组实际调用配置布局、134项前端回归、类型检查、H5/微信构建、H5日历4视口和记账16组触摸回归通过。微信iPhone 5模拟器日历、物品、新增记账实际滚动及回顶截图验证通过，页头、底栏和键盘保持固定，回顶恢复10px初始间距。

PARTIAL：未在微信工具手动逐页检查全部配置，其余调用配置已由104组组件运行回归覆盖。NOT_RUN（补充）：手机微信、iOS Safari、部署发布；数据库/API/后端及真实账务写入不适用。本轮无必需FAIL/BLOCKED；CLI服务端口关闭与早期窗口控制错误已通过原生工具界面复测替代，无安全设置变更。详见[迭代与截图](../10-iterations/2026/10/navigation-scroll-gap/README.md)。


## 2026-10-03｜体验版分享回调注册整改

PASS：20个路由页面改为显式分享选项，移除依赖App初始化顺序的全局mixin；实际uni-app初始化复现App未就绪时全局回调缺失并缓存，修复前21项失败、修复后24项分享回归及154项全量回归通过。类型检查、H5/微信生产构建、20页生产选项原生回调检查及PNG一致性通过；微信工具首页分享框标题与固定欢迎文案图正确，无财务截图，取消未发送。

PARTIAL：工具只手动抽查首页；NOT_RUN（补充）：手机体验版新包复测与好友接收打开，原手机现象的唯一根因未取得调用栈证明。未上传或发布。完整需求、设计、命令及回退见[本轮记录](../10-iterations/2026/10/wechat-experience-share/README.md)。


## 2026-10-03｜分享欢迎图改用服务器资源

PASS：复用staticResource的公开HTTPS图片，远端HTTP200、image/png、500×400、17580字节，与原图内容相同；删除微信本地复制，原图及渲染输出移到offloaded-static-assets/wx，不再打包。23项分享及153项完整前端回归、类型、H5/微信构建和20页实际生产回调检查通过；工具首页分享框远端欢迎图与标题正常显示，取消未发送。

PARTIAL：工具仅手动抽查首页。NOT_RUN（补充）：手机新包图片加载、好友接收打开；未上传发布或改变服务器权限。完整记录见[本轮迭代](../10-iterations/2026/10/wechat-share-remote-image/README.md)。


## 2026-10-04｜微信发现新版本后强制更新

PASS：新增全局更新守卫及专用更新页，微信报告新包后阻止继续使用旧界面，下载完成仅允许重启更新；失败/超时保留拦截并提示关闭重开，不清业务缓存。11项定向、165项前端回归、类型、H5/微信构建、实际生产包接线/H5排除及21页分享回归通过；微信工具官方更新模拟成功重启回首页、失败确认后仍拦截、原生跳页被拦回，无业务写入。

PARTIAL：只实测一款工具模拟器。NOT_RUN（补充）：手机正式版跨版本升级及上传发布；需先上线含本功能的版本，不能追溯执行尚未包含本逻辑的旧包，也不能保证微信报告更新前或离线时一定最新版。无数据库/API/后端变更；分享问题不据此宣称修复。完整证据见[本轮迭代](../10-iterations/2026/10/wechat-required-update/README.md)。


## 2026-10-04｜账单与账户逻辑删除修复

PASS：真实MyBatis SQL复现markDeleted + updateById排除deleted字段；账单和账户改显式deleted=1、用户/未删除条件与删除/更新审计，并检查影响行数。Java25全量测试与打包99项中95通过、4条件跳过，本次DEV MySQL5项全通过，覆盖四类账单、关联退款、重复删除/他人拒绝、余额恢复、删除查询剔除和零行更新事务回滚。过时Windows日志测试断言已同步到现有DEV配置。退款、物品、文件、通知配置、待办未发现同类SQL写法缺陷。

PARTIAL：DEV身份为夹具，其他入口是SQL核查，未替代全部HTTP/MinIO验收。NOT_RUN（补充）：微信真机、部署与历史受影响余额逐笔核对；只读审计SQL已提供，不自动修补旧数据。无前端/Schema变更。本轮必需验证无FAIL/BLOCKED，详见[完整迭代](../10-iterations/2026/10/logical-delete-fix/README.md)。


## 2026-10-04｜日历月度汇总与当天收支

PASS：日历卡片显示所选月支出/收入/结余，单日“收 / 支”位于笔数左侧；165/165前端回归、类型检查、H5/微信构建与4视口H5只读夹具运行验证通过，覆盖切日不改月汇总、切月更新、空日、失败重试和长金额无横向溢出。PARTIAL：运行证据限于H5夹具；NOT_RUN（补充）：微信真机、真实账号、部署/发布。无后端/数据库/API契约变更。见[完整记录](../10-iterations/2026/10/calendar-month-summary/README.md)。


## 2026-10-04｜物品与账户详情修复

PASS：账户金额以无千分位字符串回填，资金余额/信贷欠款保留负值；编辑弹层防止点击冒泡、保存后更新共享账户缓存。账户流水支持50笔分页、总数、触底/按钮加载、错误重试与筛选响应隔离；物品图表改普通view绘制并预留固定栏安全区。169/169前端回归、类型检查、H5/微信构建、4视口12个生产H5夹具场景通过，验证123笔跨年流水与62笔筛选流水，横屏不遮挡重试按钮；微信产物无canvas并包含分页事件。

PARTIAL：运行证据为H5合成接口夹具；NOT_RUN（补充）：微信工具/真机、真实账户接口验收、部署/发布。无后端/数据库/API契约变更，本轮不重证账务事务和权限。见[完整迭代](../10-iterations/2026/10/item-account-detail-fixes/README.md)。


## 2026-10-12｜Android 微信全局金额格式化

PASS：共享 formatYuan 改为按分四舍五入、手动千分位，消除 Intl/toLocaleString 参数差异。整数隐藏 .00，非整数固定两位，负金额与舍入为零保持正确。覆盖首页、日历、资产、账户/账单详情、记账账户选择与提示、退款、物品列表/详情/图表及账单无障碍标签。4 项针对性回归、173 项前端回归、类型检查、H5/微信生产构建及实际微信产物两类兼容环境的组件渲染数据验证通过。

PARTIAL：Android 行为为隔离模拟，未取得手机新包画面。NOT_RUN（补充）：Android/iOS 微信新包、真实账号、H5 浏览器视觉复测和上传发布。后端/数据库/API 无变更，无本轮必需 FAIL/BLOCKED。详见[完整迭代](../10-iterations/2026/10/android-number-format/README.md)。


## 2026-10-15｜代码 Review 前置规则

PASS：已审阅 AGENTS.md、项目 README 和测试规范的本次差异，确认顺序为代码 Review、问题修复与复审通过后再测试，最终验证通过后提交推送；测试修复及远端同步产生的代码变化需重新 Review。内容一致性、本地链接检查和 `git diff --check` 通过。纯文档修改，业务测试、构建和 DEV 运行不适用；无本轮 PARTIAL、FAIL 或 BLOCKED。记录见[第三轮追加](../10-iterations/2026/09/third-round/README.md)。


## 2026-10-15｜Review 仅限本次任务改动

PASS：本次差异已审阅，AGENTS.md、项目 README 与测试规范统一限定仅 Review 本次任务新增或修改的代码及相关冲突解决差异；可读取上下文，不扩大到无关历史代码、他人已有改动或无关远端提交。Python 内容与本地链接检查、`git diff --check` 通过。纯文档修改，业务测试、构建和 DEV 运行不适用；无本轮 PARTIAL、FAIL 或 BLOCKED。


## 2026-10-15｜Jenkins 本地凭证与自动发布（历史授权已撤销）

PASS：本次差异 Review、文档内容/本地链接及锚点、JSON 示例、Git 忽略、目录 700/文件 600、无凭证跟踪和 `git diff --check` 通过。已创建本地 `.local/jenkins.json`，空凭证示例可提交；后端 `haji-server` / 每次前端 `haji-h5` 的长期授权、测试提交推送前置条件、两端发布顺序、源码提交和构建结果核对已写入 AGENTS.md 并同步当前规范。系统 curl 的线上文件夹只读 API 返回 HTTP 200，确认两个任务存在。

BLOCKED（后续鉴权验收）：用户名/API Token 未填写。NOT_RUN：真实 Jenkins 构建及线上可用性验收，本轮纯规则配置不触发业务部署。无业务实现/数据库变更，业务测试、双端构建和 DEV 联调不适用，无需执行 SQL。详见[本轮迭代](../10-iterations/2026/10/jenkins-auto-release/README.md)。


## 2026-10-15｜Jenkins 真实凭证及发布验证（历史记录）

PASS：用户填入本地凭证后，真实身份认证通过；GitHub/Gitee/本地 `main` 同为 `9c58af6`。使用 `BRANCH=main`，后端队列 113 → haji-server #34 SUCCESS，远端目录更新到目标提交、容器运行，公开接口 HTTP 200/code=0；随后 H5 队列 115 → haji-h5 #28 SUCCESS，类型检查、H5 编译和 Nginx 配置检查通过，线上 HTML/入口 JS/两份 CSS 全部 HTTP 200、类型正确。凭证未输出/跟踪，目录 700、文件 600。此前凭证缺失的 BLOCKED 已解除，真实发布已执行；本轮无 FAIL/BLOCKED。

PARTIAL：公开接口及页面资源探针未替代真实账号业务、数据库/MinIO 全链路和浏览器视觉验收。微信工具/真机及小程序发布 NOT_RUN。无新增业务、Schema、Pipeline 或生产配置变化，无需手工执行 SQL。构建链接和命令证据见[本轮验收追加](../10-iterations/2026/10/jenkins-auto-release/README.md#2026-10-15-追加真实凭证与发布验收)。


## 2026-10-15｜撤销自动发布与清理本地凭证

用户最新决定：后端、H5 与微信小程序后续均自行发版，撤销先前 Jenkins 自动发布授权，也不再要求代理主动触发 Gitee 同步。当前工程规则、README、运维/测试规范已按此收口；原有 Review、测试及 GitHub 提交推送规则继续生效。旧自动发布档案标为“历史，已撤销”，既往 #34/#28 实测仅作历史证据。

已删除本机 Jenkins 凭证、版本化空模板、未完成的 Gitee 同步迭代草稿，以及本会话创建的临时发布/验证程序和相关临时记录；未读取或输出密钥。此前 Gitee 新令牌停在账号验证，未由代理生成/保存，本轮不操作远端账户令牌。原有 Jenkinsfile、线上任务、Gitee 镜像与 GitHub Webhook未修改，无业务/数据库变更，无需执行 SQL。PASS：本次差异 Review、删除状态、当前规范一致性、本地链接/锚点和 Git 空白检查通过；业务代码/Pipeline 无差异。纯文档/清理范围无 PARTIAL/FAIL/BLOCKED，业务测试/构建/运行不适用。检查结果见[本轮记录](../10-iterations/2026/10/manual-release-only/README.md)。


## 2026-10-17｜取消 Gitee 镜像并改为本机直接双推

PASS：Gitee Pull 镜像已取消（管理页空列表），GitHub 对应同步 Webhook 已停用（Active=0）。Gitee Webhooks 页面显示当前仓库没有使用 Webhook。本机 origin 保留 GitHub 拉取，两个 pushurl 分别直接推送 GitHub 和 Gitee；gitee remote 用于独立核对。初始 Gitee main 落后本地一个已有提交 d97e218，没有独有提交，无需强推。

本轮只修改 Git 本机配置和工程文档，无业务、数据库、SQL 或发布操作。PASS：本机 `git push origin main` 已将 Gitee 快进到 d97e218，随后两端 ls-remote 与本地一致；文档链接/锚点、remote 配置断言和 Git 空白检查通过。同步复验和最终交付证据见[本轮档案](../10-iterations/2026/10/gitee-direct-push/README.md)；业务测试、构建及 DEV 联调不适用。


## 2026-10-18｜每次修改后说明更新范围

- requirement/design：AGENTS.md 新增最终汇报要求，逐项说明后端、H5、微信小程序及其他受影响服务是否需要更新和原因；涉及 Migration、SQL、配置或静态资源时说明操作、实际执行状态与必要顺序。无需部署时明确告知，无自动发布授权变化。
- database/api/backend/frontend：纯文档修改，无业务、数据库或配置变化；本次无需更新任何服务或客户端，无需执行 SQL。
- testing/commands：Review 仅覆盖本次新增规则与本条审计记录，核对需求和用户自行发版边界，无未解决问题；Python 内容断言通过，新增文本无 Markdown 链接，`git diff --check` 退出 0。
- verification：规则内容与 Git 空白检查 PASS；业务测试、构建及 DEV 运行因纯文档修改不适用，无本轮 PARTIAL、FAIL 或 BLOCKED。
- rollback：回退本次文档提交。
- 同步：`git pull --ff-only` 返回 Already up to date；抓取并核对 GitHub/Gitee main 均与本地 HEAD 一致。stash 恢复后四份文档 SHA-256 一致，确认后删除备份；同步后复审仍无未解决问题。

## 2026-10-19｜手机还款账户列表滚动

独立遮罩替代滚动祖先的触摸取消，账户选择使用原生 scroll-view；面板高度限制让横屏返回按钮保持可见。Review 仅覆盖本轮页面、样式、两个测试文件及文档，无未解决问题。PASS：175/175 前端回归、TypeScript、H5/微信构建、四手机视口生产 H5 上下触摸滑动/末项选择/金额保留/背景关闭及微信 WXML。微信开发者工具已有项目通过 UI 验证滚轮滚至末项、选择并取消表单，未提交还款；CLI 服务端口关闭，采用 UI 替代验证，未改安全设置。

PARTIAL：H5 为合成接口，工具滚轮不等于手机手势；NOT_RUN（补充）：手机微信、Safari/Chrome 真机触摸和发布。无未解决必需 FAIL/BLOCKED。后端无需更新；H5 静态产物及微信小程序新包需由用户发布，无先后依赖；无数据库、SQL、配置或额外图片资源操作。详细命令、Review 和边界见[本轮档案](../10-iterations/2026/10/repayment-picker-scroll/README.md)。

## 2026-10-19｜微信还款金额点击误关闭

微信工具复现点击金额框后弹窗消失，定位主遮罩 click.self 编译后未保留过滤。主表单改独立同级遮罩，输入与面板祖先无关闭事件，账户选择回填和金额规则不变。PASS：仅本轮差异 Review、176 项前端回归、类型检查、H5/微信构建、生产 H5 四视口；微信模拟器实际金额编辑为 12.34、账户选择后保留、取消和背景关闭，未提交还款。PARTIAL：桌面模拟器/H5 合成接口；NOT_RUN（补充）：手机软键盘及发布后验收，无未解决必需 FAIL/BLOCKED。后端无需更新；微信小程序新包及 H5 静态构建由用户发布，无先后依赖，无数据库、SQL、配置或额外图片操作，本轮未发布。详见[本轮档案](../10-iterations/2026/10/repayment-amount-input/README.md)。

同类历史弹窗 PARTIAL：微信可达 7 处，2 处运行复现、5 处源码/产物确认而运行待验；不计入本轮新增代码的 Review 问题。位置及风险见[清单](../10-iterations/2026/10/repayment-amount-input/README.md#追加分析其他微信页面同类风险)。

## 2026-10-19｜微信退款金额输入误关闭

退款输入及面板祖先移除关闭事件，独立同级遮罩保留提交中禁止关闭，金额/幂等业务不变。本轮 Review 仅覆盖修改页面、样式、2 个新增回归与必要文档，无未解决新增问题。PASS：178 项前端回归、类型检查、H5/微信构建、生产 H5 支出/收入四视口共 8 场景（输入、关闭、超额、禁用、失败保留/幂等重试及刷新）、微信产物和模拟器实际修改金额为 12.34，未提交真实退款。PARTIAL：模拟器/合成接口；NOT_RUN（补充）：手机软键盘及发布。后端无需更新，微信新包与 H5 静态构建需用户发布，无先后依赖，无数据库、SQL、配置或额外图片操作，本轮未发布。

全量 36 个 SFC/16 个 scroll-view 复查：当前微信可达剩余 6 处同类历史风险（改密、删除账单/退款、删除账户、记账放弃、待办放弃、待办删除），本轮未修改；源码及 WXML 确认，删除账单标题为上轮运行复现，其余实际交互待验。详细命令与清单见[本轮档案](../10-iterations/2026/10/refund-amount-input/README.md)。

## 2026-10-24｜H5 主屏幕应用图标

线上主屏幕图标旧路径 HTTP 404，H5 入口改为引用仓库已有白底品牌图，由 Vite 生成带 /haji/ 前缀和内容哈希的 PNG，避免重新打入微信 static。仅 Review 本轮 HTML、生产产物回归脚本和必要文档，无未解决新增问题。PASS：旧产物回归先失败、修复后 favicon/主屏幕图 HTTP 200 image/png 且与源图一致；全量前端回归、类型检查、H5/微信构建、DEV 实际页面/图片 HTTP 探针、小程序未包含白底图检查。PARTIAL：资源链路验证不替代 iPhone 系统 UI；NOT_RUN（补充）：发布后手机 Safari 删除旧入口并重新添加验收。本轮无未解决必需 FAIL/BLOCKED。

仅 H5 需要由用户发布完整静态产物（含新哈希 PNG），后端和微信小程序无需更新，无数据库/SQL/环境配置操作，无发布顺序依赖；本轮未发布。命令、Review 与回滚见[本轮档案](../10-iterations/2026/10/h5-home-screen-icon/README.md)。

## 2026-10-25｜iPhone Safari 金额键盘轻触反馈

requirement/design/frontend：仅 H5 金额键盘增加直接触摸原生 switch 的系统短触感适配；保留原按钮可访问语义与单次保存入口，微信按键条件编译不变。database/api/backend 无变化，不涉及 SQL、认证、事务或幂等修改。testing/commands/verification：本轮差异 Review 及修正复审、180/180 前端回归、TypeScript、H5/微信构建、Chromium/WebKit 6 个手机视口与 2 个回退场景、原有 16 组滚动回归、DEV WebKit 触摸与空格输入、微信排除适配检查 PASS。PARTIAL：桌面引擎/只读夹具不能证明实际震感；NOT_RUN（发布后补充）：iPhone Safari 物理触感与 VoiceOver 真机验收，无未解决必需 FAIL/BLOCKED；详见[本轮档案](../10-iterations/2026/10/ios-calculator-haptics/README.md)。rollback：回退本轮接线、组件、回归与文档后重建 H5。仅 H5 需用户更新静态产物，后端/微信无需更新，本轮不发布。


## 2026-10-25 本机部署与 Jenkins 退役

本轮变更及实际验证状态见[任务记录](../10-iterations/2026/10/local-docker-deploy/README.md)；取代 Jenkins 和 Gitee 双推规则，历史记录不再作为当前操作指令。


## 2026-10-25 修改后自动发布且不备份旧版本

当前规则及本轮验证证据见[任务记录](../10-iterations/2026/10/auto-release-no-backup/README.md)；取代先前后端/H5 由用户自行发版规则。微信小程序仍独立发布，旧迭代仅作历史追溯。


发布实测：PASS：实现 `84bf371` 已推送核对，`release.py all` 退出 0，后端/H5 均发布成功（2026-10-25 20:29:20 北京时间）；容器 running/0 重启且 revision 一致，公网 API 401，H5 HTML 及 5 个入口资源内容一致。旧后端镜像已删除，无旧版本备份/网页暂存/上传残留。10 项部署安全回归、Java 25 verify（90 执行通过、6 默认跳过）、H5 类型检查/构建 PASS。PARTIAL：公开探针不替代真实账号业务全链路；无未解决必需 FAIL/BLOCKED。微信无源码变化，无需更新且未发布；无 Migration/SQL 操作，其他服务未发布。发布后纯文档证据不再次部署。


## 2026-10-30｜独立彩票功能

实现：用户表lottery_enabled默认0，不设角色；我的页待办下方按权限显示入口。DLT/SSQ官方数据本地持久化，个人单次/计划/批次/逐期快照独立于账本；即时本地兑奖、单次结果/批次到期及官方更正事件，复用Bark/pushplus。界面沿用现有薄荷绿组件。

|验收项|状态|证据与边界|
|---|---|---|
|任务新增/修改代码两轴Review及问题复审|PASS|仅本次改动；修复编辑结算、分页链路、UNKNOWN锁、事务、同步/投递旧租约与更正去重|
|Java25完整verify|PASS|107项：100执行通过，7条件跳过，JAR生成成功|
|真实DEV/Flyway/字段与Entity/权限/官方接口/兑奖/提醒状态机|PASS|V12；合成账号，官方真实数据；投递发送使用替身，仅证明状态机|
|前端回归/类型/H5及微信构建|PASS|相关24项回归；类型及两端构建退出0|
|真实H5页面和320/375/414px|PASS|入口、保存即时结算、删除弹层、20期批次、SSQ本地历史与奖金；截图见彩票iteration/evidence|
|微信开发者工具模拟器|BLOCKED|应用已启动，但原生自动控制两次30秒超时；等待工具窗口/授权状态确认|
|真实通知渠道受理|BLOCKED|尚缺用户指定的测试接收账号；不使用替身冒充真实受理|
|微信真机|NOT_RUN|补充平台验收，不等同于构建或模拟器|
|Git提交/推送/自动发布|BLOCKED|用户附件明确必需验收BLOCKED时不能跳过门槛；代码保留工作区|
|生产V12迁移|NOT_RUN|待验收后先审核/备份/正式Flyway，核对摘要再发布|

后端、H5及微信小程序均需要更新；当前均未发布，生产原版本保留。微信由用户上传发布。未给真实账号开通权限。原有业务数据、密钥、配置及备份不变。新需求和当前证据详见[彩票迭代](../10-iterations/2026/10/lottery/README.md)。


## 2026-10-30｜用户验收范围更新及真实推送

用户本轮明确“微信小程序不验证，只验证h5”，因此微信模拟器/真机运行验证从本轮必需门槛排除，历史两次连接超时记录保留，不再阻塞交付；已完成的小程序构建不等同运行验证，上传发布仍由用户负责。

PASS：DEV仅admin账号配置了Bark/pushplus。按用户“现在”的回复及已告知的接收对象，显式运行LotteryLiveNotificationDevTest（lottery.live.verify=true、lottery.live.account=admin）；两渠道各发送一条“彩票功能验收”并均返回ACCEPTED，前后lottery_enabled未变。测试隔离TodoReminderWorker，LotteryWorker关闭，未触发无关提醒。仅证明渠道受理，不宣称设备送达。

新增实际命令：Java25 mvn -f server/pom.xml -Dtest=LotteryLiveNotificationDevTest -Dlottery.live.verify=true -Dlottery.live.account=admin test，退出0。测试Key仅在内存解密，不进入命令或文档。

本轮必需功能验证与H5验收已通过，无剩余必需FAIL/BLOCKED。后续按既定流程安全保存、pull --ff-only、恢复核对、同步后复审复验，再提交推送，先正式生产V12迁移，再发布后端/H5。此处尚不宣称提交/发布已完成。


## 最终交付（2026-10-30 13:43，北京时间）

PASS：实现提交 `ba1bed0 feat(lottery): 新增独立彩票记录与定投提醒` 已普通推送 GitHub origin/main，核对远端等于本地。按用户最新要求只验H5，不执行微信模拟器/真机运行验收或上传发布。

生产正式V12迁移PASS：迁移前haji为V11，数据库单事务压缩备份及完整性核对成功；首次入口独立validate将待执行V12判为错误，DDL前安全停止，复查仍V11/无彩票表。修正为migrate(validateOnMigrate=true)内部强制校验并经复审后重试成功，不添加ignore规则。最终V12成功、10张表、9个Entity字段集/注释、权限默认0及真实账号开通数0均核对。迁移摘要 `2befcc2a90f9e19909e89f55cc1f54035c1726664ce810b7aec1cb5d38235980` 在全部检查成功后更新，未绕过发布门槛。两份数据库备份及迁移日志/收据保留于服务器私有db-backups；未创建旧应用版本备份。

发布：`python3 deploy/local/release.py all` 退出0；先后端健康检查通过，再更新H5。

|组件|需要更新|实际结果|版本/依据|
|---|---|---|---|
|后端|是，新增API、权限、同步和兑奖任务|PASS，已发布|容器running、0重启，OCI revision=ba1bed06e7453b825553256250de3bc4b78855aa；backend-release.txt时间13:43:06+08:00|
|H5|是，新增彩票页面及入口|PASS，已发布|h5-release.txt时间13:43:07+08:00；HTML、5个彩票JS模块及5个入口资源逐字节匹配本机构建|
|微信小程序|使用新彩票入口需要新版客户端|本轮未运行验收、未上传/提审/发布|按用户指令排除；此前构建通过，后续用户自行发版|
|数据库|是，先V12再应用|PASS，正式Flyway已完成|生产V12 success=1，全部实际用户lottery_enabled=0|

运行验收PASS：生产自动同步DLT30期（最新26123，13:43:25.766成功）、SSQ30期（最新2026124，13:43:26.341成功），last_error均为空，历史回填游标2；后续后台继续增量/历史补齐。不能据此宣称全部历史已回填。彩票公开接口未登录返回HTTP401/code1。仅剩当前后端镜像，无ledger-upload/ledger-migrate临时目录。原数据库、Redis、MinIO、运行密钥、文件、日志和数据备份保留。

真实通知PASS：BARK和PUSHPLUS各一条“彩票功能验收”均ACCEPTED，既有admin权限未改变；不宣称设备送达。默认所有真实用户无入口，维护者后续按用户ID设置app_user.lottery_enabled=1才能使用。

当前无未解决必需FAIL/BLOCKED。边界：DLT早于19019及未知派奖按设计待核实；完整历史渐进回填。微信运行按用户明确指令不适用，不将未执行写成PASS。最终纯文档证据提交不触发重复发布。

发布入口Java25 verify实际统计：108总/95执行通过/13条件跳过，0失败/0错误；发布构建不重复发送真实提醒。


## 权限补强最终发布（2026-10-30 13:58，北京时间）

PASS：`6980b29 fix(lottery): 禁止业务写入回写彩票权限` 已普通推送GitHub origin/main并核对一致。`python3 deploy/local/release.py backend`退出0，仅后端更新；H5无源码变化，保持原已发布版本。

|组件|最终运行版本|实际验证|
|---|---|---|
|后端|6980b2956a35f594187327d42ae36ae1f58e8650|13:58:02+08:00发布；running/0重启，OCI revision及backend-release.txt一致，公开彩票接口401/code1|
|H5|ba1bed06e7453b825553256250de3bc4b78855aa|保持13:43:07+08:00成功发布版本，无需为纯后端补强重复更新|
|生产数据库|Flyway V12 success=1|无新增Migration；原摘要保持2befcc2a90f9e19909e89f55cc1f54035c1726664ce810b7aec1cb5d38235980，实际账号开通数0|
|微信小程序|本轮未发布|按用户要求不做运行验收，后续由用户上传新版才可使用新入口|

生产自动同步及历史保留PASS：13:58:23.856 DLT、13:58:24.982 SSQ成功，各120期本地缓存，错误为空，历史回填游标5；重启未清空缓存。仅剩当前后端镜像，上传临时目录为空；数据库、业务文件、配置、密钥、日志和数据备份保留。

权限测试PASS：创建实体即使显式给1仍落库默认0；读到旧1后维护者关闭为0，再保存资料不恢复1；普通Mapper强制赋1不生效。该字段仅维护者显式SQL配置，查询仍正常读1/0，无角色系统。

本轮最终无未解决必需FAIL/BLOCKED。后端/H5已实际发布；微信运行按用户指令排除且未发布。后续纯文档证据提交无需再发布任何服务或客户端。

权限补强发布构建统计：109总/95执行通过/14条件跳过，0失败/0错误；发布前含真实DEV的完整验证为109总/101执行通过/8条件跳过。


## 2026-10-30 首页日期补充星期

PASS：最近记账日期后显示“周几”，例如“2026年10月30日 周五”；按分组日期数值构造本地 Date，不更改分组、金额或 API。仅 Review 本次 dateTitle 和必要文档差异，无未解决问题；随后 67 项相关回归、30 项日期/时区断言、TypeScript、H5/微信构建及 Chrome 四尺寸只读视觉检查 PASS。截图及命令见[本轮档案](../10-iterations/2026/10/home-date-weekday/README.md)。后端/数据库无需更新；H5 已发布 f716030（14:09:17+08:00），公开 HTML/6 个资源逐字节核对 PASS；微信需用户自行上传新版，工具/真机运行 NOT_RUN（按当前阶段规则排除，非必需）。


## 2026-10-30｜H5 优先与微信本机操作边界

requirement/design：用户明确现阶段主要是 H5；修改时微信小程序也要同步改，但不操作本机小程序测试与发布。已同步 AGENTS.md、项目 README、概览、测试与运维规范，保留小程序代码适配、相关回归、类型检查及受影响的命令行构建；不启动或通过 UI/CLI/自动化操作本机微信开发者工具进行导入、运行测试、调试、预览、上传、提审或发布。微信工具/真机验收与发布记录为 `NOT_RUN（按用户阶段规则排除，非必需）`，不阻塞 H5 交付，后续用户明确要求恢复时再执行。后端/H5 自动发布规则继续有效。

database/api/backend/frontend：仅修改工程规范及审计记录，无业务源码、数据库、API、配置或静态资源变更。原有首页日期改动及其文档由另一任务独立提交，不纳入本次规则调整。

testing/commands/verification：PASS：仅 Review 本次 8 份文档差异，确认双端同步修改、命令行检查保留、本机工具操作排除及后端/H5 发布规则无冲突，无未解决问题。执行 Python 文档检查，8 份文档的 209 个本地链接均存在，平台规则内容一致；`git diff --check` 退出 0。`git stash push` 安全保存后执行 `git pull --ff-only`，结果 Already up to date；`git stash apply` 恢复后 SHA-256 核对 8 份文档逐字节一致，再删除备份。同步后仅复审本次文档差异，无未解决问题，重新执行内容、链接和空白检查。业务测试、构建与运行验证不适用（纯文档）。微信工具/真机测试与发布未执行，按新阶段规则排除；本次无需更新任何服务或客户端，后端、H5、微信小程序均无需发布。

rollback：撤销本次规范和审计追加即可，不涉及应用或数据库回退；历史运行证据保持原样。


## 2026-10-30 星期文字层级调整

PASS：按用户反馈将首页星期拆为独立 text，12px 常规字重、较浅灰绿色，日期保留 15px 加粗，间隔 8px。仅 Review 本次首页格式/模板及作用域样式，无未解决问题；67 项回归、TypeScript、双端构建、微信产物检查和 Chrome 四尺寸只读视觉/计算样式检查均 PASS。记录见[日期星期档案](../10-iterations/2026/10/home-date-weekday/README.md)。H5 已发布 11e0e6a（21:12:14+08:00），公开 HTML 与 6 个资源核对一致；后端/数据库无需更新；微信工具/真机及发布 NOT_RUN（按用户阶段规则排除，非必需）。

## 2026-10-30 H5 发版强制刷新

本次新增每次构建唯一版本文件与H5全局探测器；发现更新显示现有薄荷绿/30px圆角风格的强制刷新弹层，Escape/遮罩不能关闭，失败可重试，刷新保留路由及本地存储。Review修复uni按钮及cancel事件编译差异后通过；194项回归、类型、双端构建、微信25页产物检查及Chrome实际交互/四尺寸视觉 PASS。首次接入前旧页面需手动刷新一次。H5实际发布成功，提交9309fd6；后端/数据库及微信客户端无需更新，微信工具/真机 NOT_RUN（按用户阶段规则排除，非必需）。证据见[迭代](../10-iterations/2026/10/h5-required-refresh/README.md)。

发布闭环：`9309fd6 feat(app): 新增H5发版强制刷新弹窗` 已推送GitHub origin/main并核对一致，`python3 deploy/local/release.py h5`退出0，2026-10-30 22:13:57+08:00发布成功。公开HTML、5个静态资源及版本文件与产物逐字节一致，版本标识存在于JS；服务器H5记录一致，无残留上传/站点暂存目录。后端无需更新，仍为6980b29、running/0重启，公开未登录API401。数据库无需操作；微信客户端无需更新，工具/真机仍按阶段规则NOT_RUN，Safari/iOS真机未验收。无未解决必需FAIL/BLOCKED。上线证据后续仅文档提交，无需重复发布任何服务或客户端。

## 2026-10-30 关于与帮助手动强制刷新

根据用户圈图移除两端帮助页“数据”整节及反馈卡，H5在FAQ下方新增薄荷刷新图标/白色圆角设置按钮，点击复用全局强制刷新弹窗；同版本也能强制重载，自动/手动并发只保留一个弹窗，重试及存储/路由保留沿用既有机制。Review修复原生按钮默认边框后PASS；196项回归、TypeScript、双端构建、微信25页产物检查及Chrome实际鼠标点击/同版本刷新/503重试/四尺寸视觉PASS。浏览器验收为隔离业务API的本地生产包与非真实身份标记，不声称后端真实登录验收。H5已实际发布e5405ec；后端/数据库无需更新，微信共享移除占位区需用户自行发版，工具/真机NOT_RUN（按阶段规则排除，非必需）。见[本轮迭代](../10-iterations/2026/10/help-force-refresh/README.md)。

上线闭环PASS：`e5405ec feat(app): 在帮助页新增手动强制刷新入口` 已普通推送GitHub origin/main并核对一致；`python3 deploy/local/release.py h5`退出0，2026-10-30 22:29:51+08:00发布成功。公开HTML、7个静态资源（含帮助页JS/CSS）及版本JSON与产物逐字节一致，版本标识存在于入口，服务器H5记录一致，旧站点及临时目录清理。后端/数据库无需更新，后端仍6980b29、running/0重启、未登录API401。微信仅代码/构建同步删除圈出区，需用户自行上传新版；工具/真机及发布NOT_RUN（按阶段规则排除，非必需）。无未解决必需FAIL/BLOCKED。后续纯上线证据文档提交无需重复发布。

## 2026-10-30 彩票首页精简与默认定投

按用户截图移除彩票首页顶部介绍卡，默认初始化为大乐透、定投计划；保留页内切换及子页返回选择。范围Review PASS；196项前端回归、TypeScript、H5/微信命令行构建与25页微信分享检查PASS。Chrome本地实际H5包隔离只读界面验收确认默认筛选、卡片移除、切换及四尺寸无横向溢出；未调用实际业务写入，原生鼠标超时后以CDP DOM click验证，不宣称鼠标验收通过。后端/数据库无需变更；H5待发布，微信工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。详见[本轮迭代](../10-iterations/2026/10/lottery-default-plan/README.md)。

最终发布PASS：`9972acb fix(lottery): 精简首页并默认显示大乐透定投`已普通推送origin/main并核对远端一致。`python3 deploy/local/release.py h5`退出0，2026-10-30 22:42:55+08:00实际发布；公开HTML、6个静态资源（含lottery.DvVjatcw.js）及版本文件逐字节等于本地产物，静态版本5852d472-6f0a-4165-9633-3b9dcb993ecb。Chrome刷新实际线上登录页确认介绍卡数量0、active为大乐透和定投计划、既有计划正常显示，未写入任何业务记录。服务器h5-release匹配9972acb，无遗留上传/站点暂存目录。后端无需更新，保持6980b29、running/0重启；数据库无操作。微信共享源码和命令行构建已同步，使用新版界面需用户自行发布客户端；工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。无未解决必需FAIL/BLOCKED；后续仅文档证据提交无需重复发布服务或客户端。

## 2026-10-30 定投卡片进度与预计提醒

定投卡片新增最新实际购买批次的已开奖/剩余期数与预计提醒，累计金额保持原语义；后端提供progress只读对象，以官方已知开奖日期锚定尾部常规开奖日估算，跨年无锚点不猜，实际通知任务未改。Review PASS；Java25 clean verify含真实DEV：115总/107执行通过/8条件跳过；前端197项、TypeScript、H5/微信构建、25页微信分享产物及Chrome独立后台六状态/四尺寸验收PASS。无Migration、SQL或配置操作。后端/H5待同步提交后自动发布；微信工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。详见[本轮迭代](../10-iterations/2026/10/lottery-plan-progress/README.md)。

最终发布PASS：`23da1b9 feat(lottery): 展示定投批次进度与预计提醒时间`已普通推送origin/main并核对一致；`python3 deploy/local/release.py all`退出0。后端2026-10-30 23:10:08+08:00发布、H5 23:10:09+08:00发布，均为23da1b94291f0a955b1f44dfc50d0e12ba18182b；后端running/0重启，OCI revision与分组件记录一致。发布构建115总/101执行通过/14条件跳过、0失败错误；发布前含真实DEV完整验证107执行通过。公开HTML、6个静态资源（含lottery.CMfUrTfe.js）及版本JSON与本地产物逐字节匹配，静态版本327cf7c2-518a-4724-bfd8-709f87a43b10；未登录彩票API401/code1。Chrome独立后台线上页确认原20期计划为已开奖10/剩余10、预计2026-11-21晚开奖后；另一到期批次为已开奖5/剩余0、渠道已受理。未操作用户原有编辑表单或写入业务记录，尺寸覆写及独立验收页已清理。

数据库无需SQL/Migration，既有V12摘要保持2befcc2a90f9e19909e89f55cc1f54035c1726664ce810b7aec1cb5d38235980；数据、密钥、配置、日志和备份保留。仅剩当前后端镜像，无上传/站点暂存目录。微信源码/类型/构建同步，使用新卡片需用户自行发布客户端；工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。无未解决必需FAIL/BLOCKED。后续仅文档归档无需重复发布任何服务或客户端。

## 2026-10-30 彩票表单统一提示

编辑页号码、期号、倍数与购买确认等保存失败改用项目默认 Toast，移除长表单底部红字；输入、幂等键及加载失败重试保留。Review PASS；彩票回归、TypeScript、H5/微信项目构建及 Chrome 本地只读夹具 375×667/667×375 提示可见性已通过，远端同步后复审复验见[迭代档案](../10-iterations/2026/10/lottery-feedback/README.md)。微信工具/真机运行及发布 NOT_RUN（按用户阶段规则排除，非必需）；不将夹具验证视为真实业务保存验收。后端/数据库无需更新，H5 已完成本轮自动发布，微信新版提示需用户自行发布。


发布闭环PASS：`4a2222a fix(lottery): 统一表单校验与保存失败提示` 已推送origin/main并核对一致；`python3 deploy/local/release.py h5` 退出0，2026-10-30 23:14:21+08:00发布。公开HTML、6个静态资源（含彩票编辑页JS）及版本JSON逐字节匹配产物，版本97884df9-84d5-4f55-a6c3-49c6247970d2；线上独立Chrome页面375×667空期号提交显示居中Toast，未写入业务记录或操作用户原表单。服务器H5记录匹配4a2222a，无上传/站点暂存目录；公开未登录彩票API401/code1。后端无需更新，保持23da1b9、running/0重启，数据库无操作。微信代码及构建同步，需用户自行发布新版；工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。无未解决必需FAIL/BLOCKED；仅文档归档无需重复发布。

## 2026-10-30 开奖卡片个人成本与奖金

requirement/design/frontend：两彩种开奖卡片右下两行显示个人当期成本/税前奖金，复用金额格式，未知奖金待确认、无购买0。database/api/backend：无Migration/持久化写入，当前用户/彩种/期号批量汇总，排除逻辑删除及未核实/旧版本奖金。Review已修正长金额nowrap后PASS；前端200项、类型、双端构建、25页分享产物及Chrome四尺寸只读示例验证PASS。Java25 clean verify含真实DEV：116总/108执行通过/8条件跳过，0失败错误；远端Already up to date后17文件逐字节恢复，复审及真实DEV新场景/前端200项/类型复验PASS。提交推送后待自动发布后端/H5，见[本轮迭代](../10-iterations/2026/10/lottery-draw-summary/README.md)。微信工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。testing/commands/verification/rollback详见迭代。

## 发布闭环

PASS：`b6106ed feat(lottery): 在开奖卡片展示个人成本与奖金`普通推送GitHub origin/main，`git ls-remote origin refs/heads/main`与本地HEAD一致。`python3 deploy/local/release.py all`退出0，后端及H5均于2026-10-30 23:30:26+08:00发布，分组件记录及容器OCI revision均为b6106edb41ee7ad6cec2651d879a0947ef7f9749；容器running/0重启。发布构建116总/101执行通过/15条件跳过、0失败错误；发布前含真实DEV完整验证108执行通过。

PASS：公开HTML、7个静态资源（含开奖页JS/CSS入口及共享lottery模块）、haji-version.json与本地发布产物逐字节一致，静态版本0b601e07-13e7-4f59-b4a2-6e160ac4515c；公开未登录开奖API返回401。Chrome独立后台登录会话实页确认大乐透最新期个人成本/奖金显示2/0，既有中奖期显示2/5，未购买期0/0；双色球最新期0/0。线上大乐透375px无横向溢出，双色球默认视口读取正常；两彩种四尺寸已在本地构建验收。只读未新增或修改实际用户购买记录，临时页面、视口覆写及本地预览服务器均已清理。线上截图只保留本机/tmp，不提交真实用户金额画面。

后端需要更新且已发布成功；H5需要更新且已发布成功；微信共享源码、类型及命令行构建已同步，使用新界面需用户自行上传发布，工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。数据库无SQL/Migration/配置操作；数据、密钥、日志、备份保留。服务器仅保留当前后端镜像，无ledger-upload或haji.incoming残留目录；不备份旧版本、不自动回滚。无未解决必需FAIL/BLOCKED；后续仅文档归档无需重复发布服务或客户端。

## 2026-10-30 开奖成本与奖金同行

按用户补充要求将成本/奖金改为同一行并靠右下角，仅3条共享样式及当前规范变化。Review PASS；200项前端回归、类型、H5/微信项目构建、25页分享检查及Chrome两彩种四尺寸/40张状态卡几何检查PASS（标签同行、右对齐、无横向溢出）。database/api/backend无变化，无SQL/Migration/配置操作，后端无需更新；H5待同步提交后自动发布，微信需用户自行发布新布局，工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。requirement/design/frontend/testing/commands/verification/rollback详见[迭代](../10-iterations/2026/10/lottery-draw-summary-inline/README.md)。


发布闭环PASS：`314a217 fix(lottery): 将开奖成本和奖金同行靠右显示`已推送GitHub origin/main并核对一致；`python3 deploy/local/release.py h5`退出0，2026-10-30 23:37:02+08:00发布。公开HTML、7个静态资源（含开奖页JS及全局CSS）和版本JSON逐字节匹配本地产物，静态版本5ed2d703-1045-4c59-b101-6ed1bc22b6a0；公开未登录开奖API401。Chrome线上375px全部20张卡片成本/奖金标签同行，首卡为“成本2奖金0”，无横向溢出；独立页面和视口覆写已清理。线上截图只保留/tmp，未提交实际用户金额画面。

后端无需更新，仍为b6106ed、running/0重启；数据库无SQL/Migration/配置操作。H5已实际更新成功，服务器h5-release匹配314a217，无上传/站点暂存目录。微信共享样式/类型/命令行构建已同步，需用户自行发布新版；工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。本轮无未解决必需FAIL/BLOCKED；后续纯文档归档无需重复更新服务或客户端。

## 2026-10-30 彩票续买提醒购买截止时间

需求与实现：续买正文增加下期截止日期、中文星期及北京时间；DLT常规21:00、SSQ20:00。末期官方日期锚定下一期，已知官方相邻期优先，推算注明预计及休市/延期；历史批次不跳期，过截止标记，无日期待核实，已受理快照不改写。database/api/frontend无变化，无SQL/Migration/配置操作。

首轮范围Review PASS：仅正文接线、日期辅助类及相关测试；未改变权限、金额、幂等或调度。Java25 clean verify与真实DEV验证PASS（详见迭代命令和计数）；待同步复审复验、提交推送并自动发布后端。H5/微信无需客户端更新；微信工具/真机NOT_RUN（按用户阶段规则排除，非必需）。完整requirement/design/database/api/backend/frontend/testing/commands/verification/rollback见[本轮迭代](../10-iterations/2026/10/lottery-renewal-deadline/README.md)。

同步后复审复验PASS：10项文件stash/pull --ff-only/恢复且SHA256一致，远端无更新；本次范围复审无问题，7/7受影响单元及DEV综合HTTP通过，完整构建122总/114通过/8条件跳过、0失败错误。无必需FAIL/BLOCKED，待提交推送后自动发布后端。

发布闭环PASS：`9127d66 feat(lottery): 在续买提醒中增加下期截止日期和星期`已普通推送GitHub origin/main并核对等于本地HEAD。`python3 deploy/local/release.py backend`退出0，2026-10-30 23:44:21+08:00发布；后端分组件记录与容器OCI revision均为9127d662da0ccb5572653ab69f913845580092a3，running/0重启。发布构建122总/107执行通过/15条件跳过，0失败错误；发布前完整DEV验证114通过。服务器/app/app.jar与本地产物SHA256均为008ec9ca35cf17af47cc1a23227d98c4924a54c13d84bc06c3ea29308b4123cf。公开彩票API未登录HTTP401/code1；DEV真实事件正文及渠道发送参数验证通过，不发送额外真实通知、不宣称设备送达。

H5无需更新/未发布，保留314a217，公开静态版本5ed2d703-1045-4c59-b101-6ed1bc22b6a0；微信小程序无需更新/未发布，工具/真机NOT_RUN（按用户阶段规则排除，非必需）。数据库无SQL/Migration/配置操作，V12材料摘要保持2befcc2a90f9e19909e89f55cc1f54035c1726664ce810b7aec1cb5d38235980。服务器仅余本轮后端镜像，未遗留ledger-upload或haji.incoming目录，原数据、日志、密钥及备份保留，不备份旧应用、不自动回滚。无未解决必需FAIL/BLOCKED；后续仅文档归档无需再次发布服务或客户端。

## 2026-10-31 待办计划表单与逾期编辑

新增/编辑统一四模式，默认不重复；TIME拆开始日期与执行时刻，完成后保留本次计划并按实际完成时间算间隔，固定日期不重复填起点。只读预览复用正式后端规则。内容/提醒修改原地更新全部未完成项，保留ID、原逾期时间/毫秒、锚点/游标、完成历史及已发送记录；真正重排才替换。无Migration/配置/金额变更。

本次范围Review PASS；前端204项、TypeScript、H5/微信项目命令行构建PASS。Java25完整verify130总/116执行通过/14条件跳过、0失败错误；真实DEV多项保留、预览一致/无写入、权限/幂等/历史/已发送记录及Schema/Entity检查PASS。可选真实H5用例1/1 PASS，Chrome实际新增/逾期编辑保存与DB核对通过；320/375/667横屏/768无横向溢出，合成账号和临时页面/桥接已清理。首次测试清理外键问题修正并复验，无未解决必需FAIL/BLOCKED。

待同步复审复验、提交推送并自动发布后端/H5；微信工具/真机/上传发布NOT_RUN（按用户阶段规则排除，非必需），新版需用户自行发布。requirement/design/database/api/backend/frontend/testing/commands/verification/rollback详见[迭代](../10-iterations/2026/10/todo-plan-editor/README.md)。

本轮同步后复审复验PASS：38文件安全保存/恢复逐字节一致，pull --ff-only为Already up to date；后端22总/21通过/1可选UI跳过，前端204/204与类型复验通过，0失败错误。无未解决必需FAIL/BLOCKED；待提交推送后自动发布后端/H5。

发布闭环PASS：`e55eda0 fix(todo): 重构计划表单并保留逾期待办原计划`普通推送GitHub origin/main，`git ls-remote origin refs/heads/main`与当时本地HEAD一致；工作区干净后`python3 deploy/local/release.py all`退出0。后端与H5均于2026-10-31 16:15:35+08:00发布，分组件记录、latest-release及容器OCI revision均为e55eda053a4c08fa506127faa562a5f0e3cb238a；容器running/0重启。发布构建130总/113执行通过/17条件跳过、0失败错误；发布前真实DEV完整验证116通过、独立H5用例1/1通过。

公开HTML、13个静态资源（含待办清单/详情/编辑页JS与CSS、共享todoRepeat和入口）及haji-version.json逐字节匹配本地发布产物，静态版本067524c4-eddb-4223-b3d9-6c22f88e3557。服务器/app/app.jar与本地JAR的SHA256均为a23f4660fdcff7ed6f14c086dd30be81e0dca54d1bfab24e0a11a190aa3b1697。公开账户API及使用合法计划请求体的未登录preview API均HTTP401；首次用空对象核查preview得到参数校验400，改用合法计划后确认鉴权401，不以无效请求代替鉴权验证。

Chrome独立正式页面确认新增默认不重复；TIME以10-31为开始日期、每月1日时，正式后端预览11-01/12-01/次年01-01，375px无横向溢出。只切换空表单并调用只读预览，未保存或修改生产待办；正式截图见待办计划迭代/evidence/h5-production-preview-375.png。临时页面和viewport覆写已清理。

后端需要更新且已实际发布成功；H5需要更新且已实际发布成功，刷新可用；微信共享源码/类型/命令行构建已同步，使用新版需用户自行上传发布，工具/真机/上传发布NOT_RUN（按用户阶段规则排除，非必需）。数据库无需SQL/Migration/配置操作，V12材料摘要仍为2befcc2a90f9e19909e89f55cc1f54035c1726664ce810b7aec1cb5d38235980；保留数据、运行密钥、日志和现有备份。服务器仅余当前后端镜像，无ledger-upload或haji.incoming目录，不备份旧应用、不自动回滚。无未解决必需FAIL/BLOCKED；后续仅文档归档无需再次更新服务或客户端。

## 2026-10-31 微信小程序剥离彩票

PASS：编译时剥离微信四个彩票路由、我的入口/导航、API 与样式；全量扫描21页/140个微信产物文件无彩票相关文件名/代码/文案，H5保留四路由、入口、API、样式。四个修改源文件的H5预处理结果与修改前一致（忽略空行）。权限true/false实际模板渲染覆盖H5按权限显示、微信始终无入口。范围Review及前端206/206、TypeScript、双端项目命令行构建PASS；初次测试夹具问题已修正并复验，无未解决必需FAIL/BLOCKED/PARTIAL。

database/api/backend无变化，无SQL/Migration/配置操作；后端与H5无需更新/未发布，H5线上保持现状。微信小程序需用户自行上传发布新版；工具/真机及发布NOT_RUN（按用户阶段规则排除，非必需）。同步后复审复验PASS：20文件安全保存/恢复SHA256一致，pull --ff-only无远端更新，前端206/206、类型及产物扫描复验通过；无冲突。提交推送以本轮Git记录为准。requirement/design/database/api/backend/frontend/testing/commands/verification/rollback详见[本轮迭代](../10-iterations/2026/10/lottery-wechat-exclusion/README.md)。

## 2026-10-31 彩票平台永久规则

按用户要求在根目录AGENTS.md明确永久边界：微信禁止包含彩票功能，账号权限开启也无入口/页面，构建产物必须剥离相关内容；H5保留原功能和权限。后续开发、重构及跨端同步必须遵守，恢复微信工具操作不解除该限制；相关修改须回归权限开启/关闭两种状态并检查双端产物。仅工程规则及审计文档变化，Review范围限本次文档；不以本文宣称新增运行验收。见[追加记录](../10-iterations/2026/10/lottery-wechat-exclusion/README.md#2026-10-31-追加永久工程规则)。本次无需更新任何服务或客户端，后端、H5和微信小程序均无需发布。

## 2026-10-31 H5 新功能与微信已有功能维护边界

按用户要求明确 H5 为核心：后续新功能仅做 H5，微信小程序不再新增功能；修改两端共有的已有功能时随 H5 同步维护，H5 独有功能仍仅维护 H5。共享代码保持小程序已有功能兼容，验证按实际影响范围执行；彩票微信永久禁入及本机微信工具操作排除规则继续生效。仅修改规则及审计文档，不涉及业务代码、数据库或运行环境；本次无需更新任何服务或客户端，后端、H5、微信小程序均无需发布。本次文档 Review、内容/307 个本地链接及空白检查 PASS；业务验证不适用（纯文档）。检查证据见[本轮档案](../10-iterations/2026/10/h5-only-new-features/README.md)。
