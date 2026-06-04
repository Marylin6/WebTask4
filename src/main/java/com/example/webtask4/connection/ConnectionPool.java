package com.example.webtask4.connection;

import com.example.webtask4.exception.StoreException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ConnectionPool {

    private static final String URL =
            "jdbc:mysql://localhost:3306/webapp?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static final int POOL_SIZE = 10;
    private static final ConnectionPool INSTANCE = new ConnectionPool();
    private static final BlockingQueue<Connection> pool = new ArrayBlockingQueue<>(POOL_SIZE);

    private ConnectionPool() {

        try {
            for (int i = 0; i < POOL_SIZE; i++) {
                pool.offer(
                        DriverManager.getConnection(URL, USER, PASSWORD)
                );
            }

        } catch (SQLException e) {
            throw new StoreException(
                    "Pool initialization failed",
                    e
            );
        }
    }

    public static ConnectionPool getInstance() {
        return INSTANCE;
    }

    public static Connection getConnection() {
        try {
            return pool.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new StoreException(
                    "Connection acquire failed",
                    e
            );
        }
    }

    public static void releaseConnection(Connection connection) {
        if (connection != null) {
            pool.offer(connection);
        }
    }
}