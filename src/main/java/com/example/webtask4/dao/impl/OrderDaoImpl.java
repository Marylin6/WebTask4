package com.example.webtask4.dao.impl;

import com.example.webtask4.dao.OrderDao;
import com.example.webtask4.model.Order;
import com.example.webtask4.util.ConnectionFactory;

import java.sql.*;
import java.util.*;

public class OrderDaoImpl implements OrderDao {

    public void save(Order order) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO orders(user_id, product) VALUES (?, ?)")) {

            ps.setInt(1, order.getUserId());
            ps.setString(2, order.getProduct());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Order> findByUserId(int userId) {
        List<Order> list = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM orders WHERE user_id = ?")) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("product")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
