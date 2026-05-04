package com.sangeetsoul.servlet;

import com.sangeetsoul.model.User;
import com.sangeetsoul.service.AuthService;
import com.sangeetsoul.util.CookieUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            User user = authService.login(username, password);
            if (user == null) {
                req.setAttribute("error", "Invalid username or password");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }

            String role = isAdminUser(user) ? "ADMIN" : "USER";
            CookieUtil.add(resp, "user_name", user.getUsername(), 3600);
            CookieUtil.add(resp, "user_full", user.getFirstName() + "_" + user.getLastName(), 3600);
            CookieUtil.add(resp, "user_role", role, 3600);

            if ("ADMIN".equals(role)) {
                resp.sendRedirect(req.getContextPath() + "/admin");
            } else {
                resp.sendRedirect(req.getContextPath() + "/home");
            }
        } catch (Exception e) {
            req.setAttribute("error", "Login failed: " + e.getMessage());
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    private boolean isAdminUser(User user) {
        String username = user.getUsername() == null ? "" : user.getUsername().trim();
        String email = user.getEmail() == null ? "" : user.getEmail().trim();
        return "admin".equalsIgnoreCase(username)
                || "administrator".equalsIgnoreCase(username)
                || "admin@sangeetsoul.com".equalsIgnoreCase(email);
    }
}
