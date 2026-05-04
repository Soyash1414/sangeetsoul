package com.sangeetsoul.service;

import com.sangeetsoul.dao.ProductDao;
import com.sangeetsoul.dao.impl.ProductDaoImpl;
import com.sangeetsoul.model.Product;

import java.sql.SQLException;
import java.util.List;

public class ProductService {
    private final ProductDao dao = new ProductDaoImpl();

    public List<Product> list() throws SQLException { return dao.findAll(); }
    public Product get(int id) throws SQLException { return dao.findById(id); }
    public int add(Product p) throws SQLException { return dao.insert(p); }
    public int update(Product p) throws SQLException { return dao.update(p); }
    public int delete(int id) throws SQLException { return dao.delete(id); }
    public int count() throws SQLException { return dao.countProducts(); }
}

