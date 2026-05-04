package com.sangeetsoul.dao.impl;

import com.sangeetsoul.dao.ProductDao;
import com.sangeetsoul.model.Product;
import com.sangeetsoul.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao {
    @Override
    public List<Product> findAll() throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql =
                "SELECT p.product_id, p.name, p.price, p.stock, p.category_id, c.category_name " +
                "FROM product p JOIN category c ON c.category_id = p.category_id " +
                "ORDER BY p.product_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        }
        return list;
    }

    @Override
    public Product findById(int productId) throws SQLException {
        String sql =
                "SELECT p.product_id, p.name, p.price, p.stock, p.category_id, c.category_name " +
                "FROM product p JOIN category c ON c.category_id = p.category_id " +
                "WHERE p.product_id = ? LIMIT 1";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return map(rs);
            }
        }
    }

    @Override
    public int insert(Product p) throws SQLException {
        String sql = "INSERT INTO product (name, price, stock, category_id) VALUES (?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setBigDecimal(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getCategoryId());
            return ps.executeUpdate();
        }
    }

    @Override
    public int update(Product p) throws SQLException {
        String sql = "UPDATE product SET name=?, price=?, stock=?, category_id=? WHERE product_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setBigDecimal(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getCategoryId());
            ps.setInt(5, p.getProductId());
            return ps.executeUpdate();
        }
    }

    @Override
    public int delete(int productId) throws SQLException {
        String sql = "DELETE FROM product WHERE product_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            return ps.executeUpdate();
        }
    }

    @Override
    public int countProducts() throws SQLException {
        String sql = "SELECT COUNT(*) AS c FROM product";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt("c");
        }
    }

    private static Product map(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setProductId(rs.getInt("product_id"));
        p.setName(rs.getString("name"));
        p.setPrice(rs.getBigDecimal("price"));
        p.setStock(rs.getInt("stock"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setCategoryName(rs.getString("category_name"));
        return p;
    }
}

