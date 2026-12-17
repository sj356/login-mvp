package com.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * LoginService 单元测试。
 * 需求：PingCode LOGIN-1（AC-1 ~ AC-4）、LOGIN-4（AC-1-1 / AC-1-2）；用例：LOGINT-1 ~ LOGINT-5 (TC-001 ~ TC-005)
 * 等价类/边界值补充用例：TC-006 ~ TC-009。
 */
@DisplayName("LoginService 单元测试（AC-1~AC-4 / AC-1-1 / AC-1-2）")
class LoginServiceTest {

    private final LoginService service = new LoginService();

    @Test
    @DisplayName("TC-001 / AC-1：正确用户名和密码 → 返回非空 Token 字符串")
    void testValidLogin() {
        String token = service.login("admin", "password123");
        assertNotNull(token, "AC-1 预期返回非空 Token");
        assertTrue(token.startsWith("TOKEN-"), "AC-1 预期以 TOKEN- 开头");
    }

    @Test
    @DisplayName("TC-005 / AC-1-1：Token 为可审计格式 TOKEN-<username>-<13 位毫秒时间戳>")
    void testTokenFormatAuditable() {
        long before = System.currentTimeMillis();
        String token = service.login("admin", "password123");
        long after = System.currentTimeMillis();

        assertNotNull(token, "AC-1-1 预期返回非空 Token");
        assertTrue(token.matches("TOKEN-admin-\\d{13}"),
                "AC-1-1 预期格式 TOKEN-admin-<13位毫秒时间戳>，实际: " + token);
        long issuedAt = Long.parseLong(token.substring("TOKEN-admin-".length()));
        assertTrue(issuedAt >= before && issuedAt <= after,
                "AC-1-1 签发时间戳应落在调用前后之间: before=" + before + ", issuedAt=" + issuedAt + ", after=" + after);
    }

    /** TC-002 / TC-004 / TC-006 / TC-007：错误密码、用户不存在、大小写不符、首尾空格 → null */
    static Stream<Arguments> wrongCredentials() {
        return Stream.of(
                Arguments.of("TC-002/AC-2 错误密码", "admin", "wrongpass"),
                Arguments.of("TC-004/AC-4 用户不存在", "unknown_user", "password123"),
                Arguments.of("TC-006/AC-2 用户名大小写不符", "Admin", "password123"),
                Arguments.of("TC-006/AC-2 密码大小写不符", "admin", "PASSWORD123"),
                Arguments.of("TC-007/AC-2 用户名带前导空格", " admin", "password123"),
                Arguments.of("TC-007/AC-2 密码带尾随空格", "admin", "password123 ")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} → null")
    @MethodSource("wrongCredentials")
    void testWrongCredentials(String caseId, String username, String password) {
        assertNull(service.login(username, password), caseId + " 预期返回 null");
    }

    /** TC-003 / AC-3：用户名或密码为 null 或 "" → null */
    static Stream<Arguments> emptyCredentials() {
        return Stream.of(
                Arguments.of("TC-003/AC-3 用户名空串", "", "password123"),
                Arguments.of("TC-003/AC-3 密码空串", "admin", ""),
                Arguments.of("TC-003/AC-3 用户名 null", null, "password123"),
                Arguments.of("TC-003/AC-3 密码 null", "admin", null),
                Arguments.of("TC-003/AC-3 均为 null", null, null)
        );
    }

    @ParameterizedTest(name = "[{index}] {0} → null")
    @MethodSource("emptyCredentials")
    void testEmptyCredentials(String caseId, String username, String password) {
        assertNull(service.login(username, password), caseId + " 预期返回 null");
    }

    /** TC-008 / AC-3 边界：纯空格不是空串，会进入凭证比对后返回 null 且不抛异常 */
    static Stream<Arguments> whitespaceCredentials() {
        return Stream.of(
                Arguments.of("TC-008 用户名纯空格", " ", "password123"),
                Arguments.of("TC-008 密码纯空格", "admin", " "),
                Arguments.of("TC-008 均为纯空格", "   ", "   ")
        );
    }

    @ParameterizedTest(name = "[{index}] {0} → null")
    @MethodSource("whitespaceCredentials")
    void testWhitespaceOnlyCredentials(String caseId, String username, String password) {
        assertNull(service.login(username, password), caseId + " 预期返回 null");
    }

    /** TC-009 / AC-3 边界：超长输入（10 000 字符）不抛异常，返回 null */
    static Stream<Arguments> overlongCredentials() {
        String longText = "a".repeat(10000);
        return Stream.of(
                Arguments.of("TC-009 用户名超长", longText, "password123"),
                Arguments.of("TC-009 密码超长", "admin", longText)
        );
    }

    @ParameterizedTest(name = "[{index}] {0} → null")
    @MethodSource("overlongCredentials")
    void testOverlongCredentials(String caseId, String username, String password) {
        assertNull(service.login(username, password), caseId + " 预期返回 null 且不抛异常");
    }
}