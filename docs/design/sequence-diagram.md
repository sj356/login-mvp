# 时序图：一次 `login(username, password)` 调用

![时序图](sequence-diagram.png)

```mermaid
sequenceDiagram
    autonumber
    participant C as 调用方（测试/客户端）
    participant S as :LoginService
    participant K as 预置凭证常量

    C->>S: login(username, password)
    S->>S: 非空校验（AC-3）：username / password 为 null 或 ""
    alt 任一为空
        S-->>C: return null（AC-3）
    else 均非空
        S->>K: VALID_USER.equals(username) && VALID_PASS.equals(password)
        K-->>S: boolean matched
        alt matched == true（AC-1 / AC-1-1）
            S-->>C: "TOKEN-" + username + "-" + System.currentTimeMillis()
        else 不匹配（AC-2 / AC-4）
            S-->>C: return null
        end
    end
```

要点：

1. **AC-3 优先判定**：任一入参为 `null` 或 `""` 直接返回 `null`，不再访问凭证常量。
2. **凭证匹配使用 `&&`**：V1.1 缺陷 `LOGIN-3` 曾把 `&&` 写成 `||`，导致错误密码 / 不存在用户也返回 Token；修复提交 `95296a5`（PR #2 squash 后 main 为 `2b4d64f`）。
3. **Token 格式（V1.2 变更 `LOGIN-4`）**：`TOKEN-<username>-<毫秒时间戳>`，由提交 `8c019e5`（PR #3 → `0ff9384`）引入。