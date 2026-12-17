# 接口契约：`LoginService.login(username, password)`

> 需求来源：PingCode `LOGIN-1`（AC-1 ~ AC-4）、`LOGIN-4`（AC-1-1 / AC-1-2）
> 对应代码：`src/main/java/com/demo/LoginService.java`
> 版本：V1.2（main `0ff9384`）

## 1. 定位

本项目是极简 Java 控制台程序（无 HTTP 接口），这里的「接口」指 `com.demo.LoginService` 对外暴露的 Java 方法。

## 2. 方法签名

```java
package com.demo;

public class LoginService {
    public String login(String username, String password);
}
```

- 构造器：无参构造 `new LoginService()`，无初始化依赖。
- 依赖：无外部依赖（不使用数据库、网络、文件）。

## 3. 输入

| 参数 | 类型 | 允许为 null | 说明 |
|---|---|---|---|
| `username` | `String` | 是 | 登录用户名 |
| `password` | `String` | 是 | 登录密码（明文，仅用于本次内存比对） |

## 4. 输出

| 场景 | 返回值 | 对应 AC |
|---|---|---|
| 用户名、密码均非空，且与预置凭证一致 | `"TOKEN-" + username + "-" + System.currentTimeMillis()`，例如 `TOKEN-admin-1765350000000` | AC-1、AC-1-1 |
| 用户名或密码为 `null` 或 `""` | `null` | AC-3 |
| 密码错误 | `null` | AC-2 |
| 用户名不存在 | `null` | AC-4 |

预置合法凭证（模拟数据库，类内静态常量）：

```java
private static final String VALID_USER = "admin";
private static final String VALID_PASS = "password123";
```

### 4.1 调用示例

```java
LoginService service = new LoginService();
String token = service.login("admin", "password123"); // "TOKEN-admin-1765350000000"
String bad   = service.login("admin", "wrongpass");   // null
```