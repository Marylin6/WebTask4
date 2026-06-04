package com.example.webtask4.dao.impl;

import com.example.webtask4.dao.UserDao;
import com.example.webtask4.exception.StoreException;
import com.example.webtask4.model.User;
import com.example.webtask4.connection.ConnectionPool;

import java.sql.*;
import java.util.Optional;

public class UserDaoImpl implements UserDao {

    private static final String FIND_BY_LOGIN =
            "SELECT id, login, password_hash FROM users WHERE login = ?";

    private static final String INSERT_USER =
            "INSERT INTO users(login, password_hash) VALUES(?, ?)";

    private final ConnectionPool pool = ConnectionPool.getInstance();

    @Override
    public Optional<User> findByLogin(String login) {

        Connection connection = pool.getConnection();

        try (
                PreparedStatement statement =
                        connection.prepareStatement(FIND_BY_LOGIN)
        ) {

            statement.setString(1, login);
            ResultSet resultSet =statement.executeQuery();

            if (resultSet.next()) {

                return Optional.of(
                        new User(
                                resultSet.getInt("id"),
                                resultSet.getString("login"),
                                resultSet.getString("password_hash")
                        )
                );
            }
            return Optional.empty();

        } catch (SQLException e) {

            throw new StoreException(
                    "Find user failed",
                    e
            );

        } finally {
            pool.releaseConnection(connection);
        }
    }

    @Override
    public void save(User user) {

        Connection connection = pool.getConnection();

        try (
                PreparedStatement statement =
                        connection.prepareStatement(INSERT_USER)
        ) {

            statement.setString(
                    1,
                    user.getLogin()
            );

            statement.setString(
                    2,
                    user.getPasswordHash()
            );

            statement.executeUpdate();

        } catch (SQLException e) {

            throw new StoreException(
                    "Save user failed",
                    e
            );

        } finally {
            pool.releaseConnection(connection);
        }
    }
}