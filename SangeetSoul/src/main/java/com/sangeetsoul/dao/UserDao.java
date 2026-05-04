package com.sangeetsoul.dao;

import com.sangeetsoul.model.User;

import java.sql.SQLException;
import java.util.List;

public interface UserDao {
    void insert(User user, String address) throws SQLException;
    User login(String username, String password) throws SQLException;
    List<User> findAll() throws SQLException;
    int countUsers() throws SQLException;
    int deleteById(int userId) throws SQLException;
}
