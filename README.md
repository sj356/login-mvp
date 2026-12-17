# login-mvp

综合项目实验：基于 PingCode + Git + JUnit 的用户登录验证全流程工程化实践。

## 业务范围

极简 Java 控制台服务 `LoginService.login(username, password)`：非空校验 -> 匹配预置合法凭证 -> 成功返回可审计 Token（`TOKEN-<username>-<毫秒时间戳>`），失败返回 `null`。

## 验收标准（对应 PingCode 需求 LOGIN-1 / LOGIN-4）

| AC | 场景 | 预期结果 |
| --- | --- | --- |
| AC-1 | 输入正确的用户名和密码 | 返回非空 Token 字符串（`TOKEN-` 前缀） |
| AC-2 | 正确用户名 + 错误密码 | 返回 null |
| AC-3 | 用户名或密码为空（null 或 ""） | 返回 null |
| AC-4 | 用户名不存在 | 返回 null |
| AC-1-1（LOGIN-4） | 输入正确的用户名和密码 | 返回 `TOKEN-admin-` 开头的非空字符串（`TOKEN-<username>-<13位毫秒时间戳>`） |
| AC-1-2（LOGIN-4） | 变更后回归 | AC-2、AC-3、AC-4 行为不变，仍返回 null |

## 文档（设计资产与代码同仓库管理）

- 文档索引：[docs/README.md](docs/README.md)
- 需求规格：[docs/requirements/software-requirements.md](docs/requirements/software-requirements.md)
- 接口契约：[docs/design/api-contract.md](docs/design/api-contract.md)
- 用例图 / 时序图 / 流程图：[docs/design/](docs/design/)
- 追溯矩阵：[docs/traceability-matrix.md](docs/traceability-matrix.md)

## 工程规范

- Maven 标准目录结构，JUnit 5（junit-jupiter 5.10.0 + 参数化测试），surefire 3.1.2，JaCoCo 0.8.12 覆盖率
- 分支策略：`main` 为保护分支（必须经 PR 合并，禁止直接 push / 强推 / 删除）；`feature/*` 承载需求开发与变更；`fix/*` 承载缺陷修复；`docs/*` 承载设计文档；`test/*` 承载测试补充
- Commit 规范：`type(scope): 描述 #工作项ID`，ID 必须是 PingCode 真实编号
- PR 描述必须关联需求卡片号（`关联需求：LOGIN-1` / `Closes LOGIN-1`）

## 本地运行

```bash
mvn clean test jacoco:report
# 测试报告：target/site/jacoco/index.html
```