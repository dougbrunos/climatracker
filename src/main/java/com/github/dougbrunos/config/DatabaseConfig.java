package com.github.dougbrunos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    public static Connection getConnection() {
        final String URL = "jdbc:mysql://localhost:3306/climatracker";
        final String USER = "root";
        final String PASSWORD = "admin";

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }

        return conn;
    }

}