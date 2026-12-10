package com.demo;

public class LoginService {
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";

    public String login(String username, String password) {
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;                                      // 对应 AC-3
        }
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            return "TOKEN-" + username + "-" + System.currentTimeMillis(); // 对应 AC-1
        }
        return null;                                          // 对应 AC-2/AC-4
    }
}
