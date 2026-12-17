# 核心处理流程图：`LoginService.login`

![核心处理流程图](login-flow.png)

判定顺序：

1. `username == null || username.isEmpty()` → 返回 `null`（AC-3）
2. `password == null || password.isEmpty()` → 返回 `null`（AC-3）
3. `VALID_USER.equals(username) && VALID_PASS.equals(password)` 为假 → 返回 `null`（AC-2 / AC-4）
4. 为真 → `token = "TOKEN-" + username + "-" + System.currentTimeMillis()`，返回 `token`（AC-1 / AC-1-1）

> 说明：本项目「纯空格」`" "` 不属于 `isEmpty()`，会进入凭证比对后因不等于 `admin`/`password123` 返回 `null`，结果与 AC-2 相同（见测试用例 TC-008）。