package com.sangeetsoul.service;

import com.sangeetsoul.dao.UserDao;
import com.sangeetsoul.dao.impl.UserDaoImpl;
import com.sangeetsoul.model.User;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class AuthService {
    private final UserDao userDao = new UserDaoImpl();

    public void register(String firstName, String lastName, String username, String dob, String gender,
                         String email, String number, String password, String address) throws SQLException {
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setUsername(username);
        user.setDob(Date.valueOf(dob));
        user.setGender(gender);
        user.setEmail(email);
        user.setNumber(number);
        user.setPassword(password);
        userDao.insert(user, address);
    }

    public User login(String username, String password) throws SQLException {
        return userDao.login(username, password);
    }

    public List<User> listUsers() throws SQLException {
        return userDao.findAll();
    }

    public int countUsers() throws SQLException {
        return userDao.countUsers();
    }

    public int deleteUser(int userId) throws SQLException {
        return userDao.deleteById(userId);
    }
}
