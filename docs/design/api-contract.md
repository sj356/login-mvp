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

## 5. 失败语义与异常约定

- 任何输入（`null`、空串、纯空格、超长字符串、大小写不匹配、首尾带空格）都**不抛异常**，统一返回 `null`。
- 失败原因**不区分**：密码错误（AC-2）、用户名不存在（AC-4）、输入为空（AC-3）对外都表现为 `null`，调用方统一提示「账号或密码错误」，避免账号枚举（NFR-02）。
- 不打印、不记录明文密码；失败不产生任何副作用。

## 6. 线程安全与状态

- `LoginService` 没有可变实例字段，只依赖 `static final` 常量；实例可被多线程安全共享，每次调用结果只取决于入参和当前时间戳。
- `login()` 为纯内存计算，无 I/O、无锁，实测单次调用平均 55.5 ns（有效凭证）/ 14.0 ns（无效凭证），远低于 NFR-01 的 1 ms 指标。

## 7. 边界约束与使用限制

- 用户名、密码**区分大小写且不做 trim**：`"Admin"`、`" admin"`、`"password123 "` 均视为不匹配返回 `null`（AC-2 的无效等价类，见 TC-006、TC-007）。
- 纯空格 `" "` 不是空串，会进入凭证比对后返回 `null`（TC-008）；超长输入（10 000 字符）同样返回 `null` 不抛异常（TC-009）。
- Token 不含签名、不落库，仅用于实验演示，**不可用于生产鉴权**。