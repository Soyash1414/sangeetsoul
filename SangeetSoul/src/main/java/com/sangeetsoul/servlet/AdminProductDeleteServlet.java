package com.sangeetsoul.servlet;

import com.sangeetsoul.service.ProductService;
import com.sangeetsoul.util.AdminAuth;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/product/delete")
public class AdminProductDeleteServlet extends HttpServlet {
    private final ProductService productService = new ProductService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            productService.delete(id);
        } catch (Exception ignored) {
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }
}

