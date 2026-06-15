package com.example.webtask4.connection;

import com.example.webtask4.exception.StoreException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ConnectionPool {

    private static final Logger logger = LogManager.getLogger();

    private static final String URL =
            "jdbc:mysql://localhost:3306/webapp?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "1111";

    private static final int POOL_SIZE = 10;

    private static final ConnectionPool INSTANCE =
            new ConnectionPool();

    private final BlockingQueue<Connection> pool =
            new ArrayBlockingQueue<>(POOL_SIZE);


    private ConnectionPool() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            for (int i = 0; i < POOL_SIZE; i++) {

                Connection connection =
                        DriverManager.getConnection(
                                URL,
                                USER,
                                PASSWORD
                        );

                pool.offer(connection);
            }

            logger.info("Pool created. Size: ", pool.size());

        } catch (ClassNotFoundException | SQLException e) {

            throw new StoreException(
                    "Pool initialization failed",
                    e
            );
        }
    }


    public static ConnectionPool getInstance() {
        return INSTANCE;
    }


    public Connection getConnection() {

        try {
            Connection connection = pool.take();

            System.out.println(
                    "GET connection. Available: " + pool.size()
            );

            return connection;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new StoreException(
                    "Connection acquire failed",
                    e
            );
        }
    }


    public void releaseConnection(Connection connection) {

        if (connection != null) {
            pool.offer(connection);
            System.out.println(
                    "RETURN connection. Available: " + pool.size()
            );
        }
    }
}