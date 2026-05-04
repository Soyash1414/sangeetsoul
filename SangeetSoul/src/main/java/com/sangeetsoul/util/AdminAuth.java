package com.sangeetsoul.util;

import jakarta.servlet.http.HttpServletRequest;

public class AdminAuth {
    private AdminAuth() {}

    public static boolean isAdmin(HttpServletRequest req) {
        String role = CookieUtil.get(req, "user_role");
        String username = CookieUtil.get(req, "user_name");
        return "ADMIN".equalsIgnoreCase(role)
                || "admin".equalsIgnoreCase(username)
                || "administrator".equalsIgnoreCase(username);
    }
}

