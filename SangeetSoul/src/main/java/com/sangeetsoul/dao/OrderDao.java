package com.sangeetsoul.dao;

import com.sangeetsoul.model.OrderItemView;
import com.sangeetsoul.model.OrderSummary;

import java.sql.SQLException;
import java.util.List;

public interface OrderDao {
    List<OrderSummary> listOrders() throws SQLException;
    OrderSummary getOrderSummary(int orderId) throws SQLException;
    List<OrderItemView> listOrderItems(int orderId) throws SQLException;
    int countOrders() throws SQLException;
}

