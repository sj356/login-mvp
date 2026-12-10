package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginServiceTest {
    private final LoginService service = new LoginService();

    @Test
    void testValidLogin() {                                   // AC-1
        String token = service.login("admin", "password123");
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-admin-"));        // AC-1-1 变更后断言
    }

    @Test
    void testWrongPassword() {                                // AC-2
        assertNull(service.login("admin", "wrongpass"));
    }

    @Test
    void testEmptyInputs() {                                  // AC-3
        assertNull(service.login("", "password123"));
        assertNull(service.login(null, null));
    }

    @Test
    void testUserNotFound() {                                 // AC-4
        assertNull(service.login("unknown_user", "password123"));
    }
}
