package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

    private static final String URL = System.getenv("TAPPY_DB_URL");
    private static final String USERNAME = System.getenv("TAPPY_DB_USER");
    private static final String PASSWORD = System.getenv("TAPPY_DB_PASSWORD");

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            if (URL == null || USERNAME == null || PASSWORD == null) {
                throw new SQLException("Database environment variables are missing.");
            }

            return DriverManager.getConnection(URL, USERNAME, PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
