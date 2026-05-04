package com.sangeetsoul.dao;

import com.sangeetsoul.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {
    List<Product> findAll() throws SQLException;
    Product findById(int productId) throws SQLException;
    int insert(Product p) throws SQLException;
    int update(Product p) throws SQLException;
    int delete(int productId) throws SQLException;
    int countProducts() throws SQLException;
}

