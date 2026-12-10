# login-mvp

综合项目实验：基于 PingCode + Git + JUnit 的用户登录验证全流程工程化实践。

## 业务范围

极简 Java 控制台服务 `LoginService.login(username, password)`：非空校验 -> 匹配预置合法凭证 -> 成功返回模拟 Token（`TOKEN-` + 时间戳），失败返回 `null`。

## 验收标准（对应 PingCode 需求 LOGIN-1）

| AC | 场景 | 预期结果 |
| --- | --- | --- |
| AC-1 | 输入正确的用户名和密码 | 返回非空 Token 字符串 |
| AC-2 | 正确用户名 + 错误密码 | 返回 null |
| AC-3 | 用户名或密码为空（null 或 ""） | 返回 null |
| AC-4 | 用户名不存在 | 返回 null |

## 工程规范

- Maven 标准目录结构，JUnit 5（junit-jupiter 5.10.0），surefire 3.1.2
- 分支策略：`main` 保护分支；`feature/*` 承载需求开发；`fix/*` 承载缺陷修复
- Commit 规范：`type(scope): 描述 #工作项ID`，ID 必须是 PingCode 真实编号

## 本地运行

```bash
mvn test
```
