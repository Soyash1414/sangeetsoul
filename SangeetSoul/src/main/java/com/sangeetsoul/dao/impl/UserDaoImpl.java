package com.sangeetsoul.dao.impl;

import com.sangeetsoul.dao.UserDao;
import com.sangeetsoul.model.User;
import com.sangeetsoul.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {

    @Override
    public void insert(User user, String address) throws SQLException {
        String insertUser = "INSERT INTO `user` (first_name,last_name,username,dob,gender,email,number,password) VALUES (?,?,?,?,?,?,?,?)";
        String insertCustomer = "INSERT INTO customer (user_id,name,email,phone,address) VALUES (?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(insertUser, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, user.getFirstName());
                ps.setString(2, user.getLastName());
                ps.setString(3, user.getUsername());
                ps.setDate(4, user.getDob());
                ps.setString(5, user.getGender());
                ps.setString(6, user.getEmail());
                ps.setString(7, user.getNumber());
                ps.setString(8, user.getPassword());
                ps.executeUpdate();

                int userId = resolveInsertedUserId(con, ps, user);

                try (PreparedStatement cps = con.prepareStatement(insertCustomer)) {
                    cps.setInt(1, userId);
                    cps.setString(2, user.getFirstName() + " " + user.getLastName());
                    cps.setString(3, user.getEmail());
                    cps.setString(4, user.getNumber());
                    cps.setString(5, address);
                    cps.executeUpdate();
                }
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    @Override
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM `user` WHERE username=? AND password=? LIMIT 1";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setNumber(rs.getString("number"));
                return user;
            }
        }
    }

    @Override
    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT user_id,first_name,last_name,username,email,number FROM `user` ORDER BY user_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setNumber(rs.getString("number"));
                users.add(user);
            }
        }
        return users;
    }

    @Override
    public int countUsers() throws SQLException {
        String sql = "SELECT COUNT(*) AS c FROM `user`";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt("c");
        }
    }

    @Override
    public int deleteById(int userId) throws SQLException {
        String deleteCustomer = "DELETE FROM customer WHERE user_id = ?";
        String deleteUser = "DELETE FROM `user` WHERE user_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement c = con.prepareStatement(deleteCustomer);
                 PreparedStatement u = con.prepareStatement(deleteUser)) {
                c.setInt(1, userId);
                c.executeUpdate();
                u.setInt(1, userId);
                int rows = u.executeUpdate();
                con.commit();
                return rows;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private int resolveInsertedUserId(Connection con, PreparedStatement ps, User user) throws SQLException {
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs != null && rs.next()) {
                return rs.getInt(1);
            }
        }

        String fallback = "SELECT user_id FROM `user` WHERE username=? AND email=? ORDER BY user_id DESC LIMIT 1";
        try (PreparedStatement fps = con.prepareStatement(fallback)) {
            fps.setString(1, user.getUsername());
            fps.setString(2, user.getEmail());
            try (ResultSet frs = fps.executeQuery()) {
                if (frs.next()) {
                    return frs.getInt("user_id");
                }
            }
        }
        throw new SQLException("User insert succeeded but user_id could not be resolved. Ensure user_id is AUTO_INCREMENT.");
    }
}
