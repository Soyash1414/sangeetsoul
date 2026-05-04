package com.sangeetsoul.servlet;

import com.sangeetsoul.service.AuthService;
import com.sangeetsoul.service.CategoryService;
import com.sangeetsoul.service.OrderService;
import com.sangeetsoul.service.ProductService;
import com.sangeetsoul.util.AdminAuth;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private final AuthService authService = new AuthService();
    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        try {
            req.setAttribute("totalUsers", authService.countUsers());
            req.setAttribute("totalProducts", productService.count());
            req.setAttribute("totalCategories", categoryService.count());
            req.setAttribute("totalOrders", orderService.countOrders());
            req.getRequestDispatcher("/admin.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
