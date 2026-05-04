package com.sangeetsoul.servlet;

import com.sangeetsoul.model.Product;
import com.sangeetsoul.service.CategoryService;
import com.sangeetsoul.service.ProductService;
import com.sangeetsoul.util.AdminAuth;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin/product")
public class AdminProductFormServlet extends HttpServlet {
    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminAuth.isAdmin(req)) {
            req.setAttribute("error", "Admin access required. Login with admin account.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        try {
            String id = req.getParameter("id");
            if (id != null && !id.isEmpty()) {
                Product p = productService.get(Integer.parseInt(id));
                req.setAttribute("product", p);
            }
            req.setAttribute("categories", categoryService.list());
            req.getRequestDispatcher("/admin_product_form.jsp").forward(req, resp);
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
            String id = req.getParameter("id");
            Product p = new Product();
            if (id != null && !id.isEmpty()) {
                p.setProductId(Integer.parseInt(id));
            }
            p.setName(req.getParameter("name"));
            p.setPrice(new BigDecimal(req.getParameter("price")));
            p.setStock(Integer.parseInt(req.getParameter("stock")));
            p.setCategoryId(Integer.parseInt(req.getParameter("categoryId")));

            if (p.getProductId() > 0) {
                productService.update(p);
            } else {
                productService.add(p);
            }
            resp.sendRedirect(req.getContextPath() + "/admin/products");
        } catch (Exception e) {
            req.setAttribute("error", "Save failed: " + e.getMessage());
            doGet(req, resp);
        }
    }
}

