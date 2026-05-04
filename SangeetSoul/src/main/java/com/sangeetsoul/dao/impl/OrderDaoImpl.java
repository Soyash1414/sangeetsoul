package com.sangeetsoul.dao.impl;

import com.sangeetsoul.dao.OrderDao;
import com.sangeetsoul.model.OrderItemView;
import com.sangeetsoul.model.OrderSummary;
import com.sangeetsoul.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    @Override
    public List<OrderSummary> listOrders() throws SQLException {
        String sql =
                "SELECT o.order_id, o.customer_id, o.order_date, o.status, " +
                "c.name AS customer_name, c.email AS customer_email, " +
                "p.amount, p.payment_method " +
                "FROM `order` o " +
                "JOIN customer c ON c.customer_id = o.customer_id " +
                "LEFT JOIN payment p ON p.order_id = o.order_id " +
                "ORDER BY o.order_id DESC";

        List<OrderSummary> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapSummary(rs));
            }
        }
        return list;
    }

    @Override
    public OrderSummary getOrderSummary(int orderId) throws SQLException {
        String sql =
                "SELECT o.order_id, o.customer_id, o.order_date, o.status, " +
                "c.name AS customer_name, c.email AS customer_email, " +
                "p.amount, p.payment_method " +
                "FROM `order` o " +
                "JOIN customer c ON c.customer_id = o.customer_id " +
                "LEFT JOIN payment p ON p.order_id = o.order_id " +
                "WHERE o.order_id = ? LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return mapSummary(rs);
            }
        }
    }

    @Override
    public List<OrderItemView> listOrderItems(int orderId) throws SQLException {
        String sql =
                "SELECT oi.order_item_id, oi.product_id, oi.quantity, " +
                "pr.name AS product_name, pr.price " +
                "FROM orderitem oi " +
                "JOIN product pr ON pr.product_id = oi.product_id " +
                "WHERE oi.order_id = ? " +
                "ORDER BY oi.order_item_id ASC";

        List<OrderItemView> items = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderItemView item = new OrderItemView();
                    item.setOrderItemId(rs.getInt("order_item_id"));
                    item.setProductId(rs.getInt("product_id"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setProductName(rs.getString("product_name"));
                    item.setPrice(rs.getBigDecimal("price"));
                    items.add(item);
                }
            }
        }
        return items;
    }

    @Override
    public int countOrders() throws SQLException {
        String sql = "SELECT COUNT(*) AS c FROM `order`";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt("c");
        }
    }

    private static OrderSummary mapSummary(ResultSet rs) throws SQLException {
        OrderSummary s = new OrderSummary();
        s.setOrderId(rs.getInt("order_id"));
        s.setCustomerId(rs.getInt("customer_id"));
        s.setOrderDate(rs.getDate("order_date"));
        s.setStatus(rs.getString("status"));
        s.setCustomerName(rs.getString("customer_name"));
        s.setCustomerEmail(rs.getString("customer_email"));
        s.setAmount(rs.getBigDecimal("amount"));
        s.setPaymentMethod(rs.getString("payment_method"));
        return s;
    }
}

