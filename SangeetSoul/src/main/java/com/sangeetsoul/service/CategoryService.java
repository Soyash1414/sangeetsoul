package com.sangeetsoul.service;

import com.sangeetsoul.dao.CategoryDao;
import com.sangeetsoul.dao.impl.CategoryDaoImpl;
import com.sangeetsoul.model.Category;

import java.sql.SQLException;
import java.util.List;

public class CategoryService {
    private final CategoryDao dao = new CategoryDaoImpl();

    public List<Category> list() throws SQLException { return dao.findAll(); }
    public int add(String name) throws SQLException { return dao.insert(name); }
    public int delete(int id) throws SQLException { return dao.delete(id); }
    public int count() throws SQLException { return dao.countCategories(); }
}

