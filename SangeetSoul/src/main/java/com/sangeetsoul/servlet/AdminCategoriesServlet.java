package com.sangeetsoul.servlet;

import com.sangeetsoul.service.CategoryService;
import com.sangeetsoul.util.AdminAuth;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/categories")
public class AdminCategoriesServlet extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        try {
            req.setAttribute("categories", categoryService.list());
            req.getRequestDispatcher("/admin_categories.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        try {
            String name = req.getParameter("name");
            if (name != null && !name.trim().isEmpty()) {
                categoryService.add(name.trim());
            }
        } catch (Exception ignored) {
        }
        resp.sendRedirect(req.getContextPath() + "/admin/categories");
    }
}

