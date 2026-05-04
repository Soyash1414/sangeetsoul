package com.sangeetsoul.servlet;

import com.sangeetsoul.model.OrderSummary;
import com.sangeetsoul.service.OrderService;
import com.sangeetsoul.util.AdminAuth;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/order")
public class AdminOrderDetailServlet extends HttpServlet {
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        String id = req.getParameter("id");
        int orderId;
        try {
            orderId = Integer.parseInt(id);
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/admin/orders");
            return;
        }

        try {
            OrderSummary summary = orderService.getOrderSummary(orderId);
            if (summary == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/orders");
                return;
            }
            req.setAttribute("order", summary);
            req.setAttribute("items", orderService.listOrderItems(orderId));
            req.getRequestDispatcher("/admin_order_detail.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

