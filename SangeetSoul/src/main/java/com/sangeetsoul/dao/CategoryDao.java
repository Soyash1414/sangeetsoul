package com.sangeetsoul.dao;

import com.sangeetsoul.model.Category;

import java.sql.SQLException;
import java.util.List;

public interface CategoryDao {
    List<Category> findAll() throws SQLException;
    int insert(String name) throws SQLException;
    int delete(int categoryId) throws SQLException;
    int countCategories() throws SQLException;
}

