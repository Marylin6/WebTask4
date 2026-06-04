package com.example.webtask4.dao.impl;

import com.example.webtask4.dao.OrderDao;
import com.example.webtask4.exception.StoreException;
import com.example.webtask4.model.Order;
import com.example.webtask4.connection.ConnectionPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    private static final String FIND_BY_USER =
            "SELECT id, user_id, product_name FROM orders WHERE user_id = ?";

    private static final String INSERT_ORDER =
            "INSERT INTO orders(user_id, product_name) VALUES(?, ?)";

    private static final String DELETE_ORDER =
            "DELETE FROM orders WHERE id = ?";

    private final ConnectionPool pool = ConnectionPool.getInstance();

    @Override
    public List<Order> findByUserId(int userId) {

        List<Order> orders = new ArrayList<>();

        Connection connection = pool.getConnection();

        try (
                PreparedStatement statement =
                     connection.prepareStatement(FIND_BY_USER)
        ) {

            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                orders.add(
                        new Order(
                                resultSet.getInt("id"),
                                resultSet.getInt("user_id"),
                                resultSet.getString("product_name")
                        )
                );
            }

            return orders;

        } catch (SQLException e) {

            throw new StoreException(
                    "Find orders failed",
                    e
            );

        } finally {
            pool.releaseConnection(connection);
        }
    }

    @Override
    public void save(Order order) {

        Connection connection = pool.getConnection();

        try (
                PreparedStatement statement =
                        connection.prepareStatement(
                                INSERT_ORDER
                        )
        ) {

            statement.setInt(
                    1,
                    order.getUserId()
            );

            statement.setString(
                    2,
                    order.getProductName()
            );

            statement.executeUpdate();

        } catch (SQLException e) {

            throw new StoreException(
                    "Save order failed",
                    e
            );

        } finally {
            pool.releaseConnection(connection);
        }
    }

    @Override
    public void delete(int orderId) {

        Connection connection =
                pool.getConnection();

        try (
                PreparedStatement statement =
                        connection.prepareStatement(
                                DELETE_ORDER
                        )
        ) {

            statement.setInt(1, orderId);

            statement.executeUpdate();

        } catch (SQLException e) {

            throw new StoreException(
                    "Delete order failed",
                    e
            );

        } finally {
            pool.releaseConnection(connection);
        }
    }
}