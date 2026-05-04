package com.sangeetsoul.servlet;

import com.sangeetsoul.service.OrderService;
import com.sangeetsoul.util.AdminAuth;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/orders")
public class AdminOrdersServlet extends HttpServlet {
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        try {
            req.setAttribute("orders", orderService.listOrders());
            req.getRequestDispatcher("/admin_orders.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

