package com.sangeetsoul.service;

import com.sangeetsoul.dao.OrderDao;
import com.sangeetsoul.dao.impl.OrderDaoImpl;
import com.sangeetsoul.model.OrderItemView;
import com.sangeetsoul.model.OrderSummary;

import java.sql.SQLException;
import java.util.List;

public class OrderService {
    private final OrderDao orderDao = new OrderDaoImpl();

    public List<OrderSummary> listOrders() throws SQLException {
        return orderDao.listOrders();
    }

    public OrderSummary getOrderSummary(int orderId) throws SQLException {
        return orderDao.getOrderSummary(orderId);
    }

    public List<OrderItemView> listOrderItems(int orderId) throws SQLException {
        return orderDao.listOrderItems(orderId);
    }

    public int countOrders() throws SQLException {
        return orderDao.countOrders();
    }
}

