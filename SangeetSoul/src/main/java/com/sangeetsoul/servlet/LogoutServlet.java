package com.sangeetsoul.servlet;

import com.sangeetsoul.util.CookieUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        CookieUtil.clear(resp, "user_name");
        CookieUtil.clear(resp, "user_full");
        CookieUtil.clear(resp, "user_role");
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
