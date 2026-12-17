# login-mvp 设计文档索引

| 文档 | 路径 | 说明 |
|---|---|---|
| 需求规格说明 | `docs/requirements/software-requirements.md` | 三层需求、功能需求 FR-01~FR-03（含 AC）、非功能需求、用例规约、判定表 |
| 接口契约 | `docs/design/api-contract.md` | `LoginService.login(username, password)` 方法契约（输入/输出/失败语义） |
| 用例图 | `docs/design/use-case-diagram.png` | 参与者、用例与 include/extend 关系 |
| 时序图 | `docs/design/sequence-diagram.png` | 一次 `login()` 调用的对象交互时序（V1.2） |
| 核心处理流程图 | `docs/design/login-flow.png` | 非空校验 → 凭证匹配 → 返回 Token/null 的判定流程 |
| 追溯矩阵 | `docs/traceability-matrix.md` | 需求—测试用例—代码—测试结果 双向追溯 |

> 所有设计资产与代码同仓库、同版本管理（main 保护分支，变更必须走 PR）。
> 需求工作项：PingCode 项目 `LOGIN`，用户故事 `LOGIN-1`（AC-1~AC-4）、变更故事 `LOGIN-4`（AC-1-1/AC-1-2）。