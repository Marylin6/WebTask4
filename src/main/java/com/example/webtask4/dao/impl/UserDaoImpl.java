package com.example.webtask4.dao.impl;

import com.example.webtask4.dao.UserDao;
import com.example.webtask4.model.User;
import com.example.webtask4.util.ConnectionFactory;

import java.sql.*;

public class UserDaoImpl implements UserDao {
    private static final String SELECT_WITH_LOGIN = "SELECT * FROM users WHERE login = ?";
    private static final String INSERT_USER =
            "INSERT INTO users(login, password) VALUES (?, ?)";

    public User findByLogin(String login) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_WITH_LOGIN)) {

            ps.setString(1, login);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("login"),
                        rs.getString("password")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void save(User user) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_USER)) {

            ps.setString(1, user.getLogin());
            ps.setString(2, user.getPassword());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}