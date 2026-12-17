# 需求—用例—代码 追溯矩阵

> 需求来源：PingCode 项目 `LOGIN`（`LOGIN-1`、`LOGIN-4`；缺陷 `LOGIN-3`）
> 测试库：`LOGINT`（`LOGINT-1` ~ `LOGINT-5` → TC-001 ~ TC-005）；补充用例 TC-006 ~ TC-009 为等价类/边界值推导的 JUnit 用例
> 代码版本：main `0ff9384`（V1.2）

| 需求编号 | 验收标准 | 对应设计文档章节 | 实现代码位置（类 / 方法） | 覆盖用例编号 | 测试结果 |
|---|---|---|---|---|---|
| FR-01 登录凭证校验 | AC-1 | 需求规格 §2/§4；接口契约 §4；时序图「matched == true」分支；流程图「返回 token」 | `com.demo.LoginService#login`（成功分支） | TC-001 | 通过 |
| FR-01 登录凭证校验 | AC-2 | 接口契约 §4；时序图「不匹配」分支；流程图第 3 个判定 | `LoginService#login`（`&&` 匹配失败分支） | TC-002、TC-006、TC-007 | 通过（缺陷 LOGIN-3 修复后） |
| FR-01 登录凭证校验 | AC-3 | 需求规格 §4 扩展场景 2a；接口契约 §4；时序图「任一为空」分支；流程图第 1、2 个判定 | `LoginService#login`（非空校验分支） | TC-003、TC-008、TC-009 | 通过 |
| FR-01 登录凭证校验 | AC-4 | 需求规格 §4 扩展场景 3b；接口契约 §4；流程图第 3 个判定 | `LoginService#login`（`&&` 匹配失败分支） | TC-004 | 通过 |
| FR-02 可审计 Token 格式 | AC-1-1 | 接口契约 §4；时序图「TOKEN- 返回」；流程图 token 生成节点 | `LoginService#login`（Token 拼装语句） | TC-005 | 通过 |
| FR-02 可审计 Token 格式 | AC-1-2 | 需求规格 §2 FR-02；时序图 V1.2 变更注记 | `LoginService#login`（失败分支保持不变） | 回归：TC-002、TC-003、TC-004 | 通过 |
| FR-03 统一失败语义与健壮性 | AC-3-1 | 需求规格 §3 NFR-02；接口契约 §5 | `LoginService#login`（统一 `return null`） | TC-002 与 TC-004 结果一致性断言 | 通过 |
| FR-03 统一失败语义与健壮性 | AC-3-2 | 需求规格 §2 FR-03；接口契约 §7 | `LoginService#login` | TC-006、TC-007、TC-008、TC-009 | 通过 |
| NFR-01 性能 | ≤ 1 ms/次 | 需求规格 §3 | `LoginService#login` | 基准程序（200 000 次计时） | 通过（55.5 ns/次，有效凭证） |
| NFR-02 安全 | 失败不区分原因 | 需求规格 §3 | `LoginService#login` | TC-002、TC-004 | 通过 |
| NFR-03 可用性 | 空/空白输入不抛异常 | 需求规格 §3 | `LoginService#login` | TC-003、TC-008 | 通过 |
| NFR-04 可靠性 | 超长输入不抛异常 | 需求规格 §3 | `LoginService#login` | TC-009 | 通过 |

## 反向追溯说明

- 每个用例都至少指向一条 FR/AC（TC-001→AC-1；TC-002→AC-2；TC-003→AC-3；TC-004→AC-4；TC-005→AC-1-1；TC-006→AC-2/AC-4；TC-007→AC-2；TC-008→AC-3；TC-009→AC-3）。
- 每条 FR 至少有一条用例覆盖：FR-01 → TC-001~004、TC-006~009；FR-02 → TC-005（回归 TC-002~004）；FR-03 → TC-006~009。
- 缺陷 `LOGIN-3` → 关联用例 `LOGINT-4`（TC-004）与 `LOGINT-2`（TC-002）→ 修复提交 `95296a5` → main `2b4d64f`（PR #2）。