package com.example.webtask4.util;

import java.sql.*;

public class ConnectionFactory {

    private static final String URL =
            "jdbc:mysql://localhost:3306/webapp?useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}