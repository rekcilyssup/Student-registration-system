package com.student.registration.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton Database Connection Manager using Raw JDBC.
 * It manages the connection to the PostgreSQL database.
 */
public class DBConnectionManager {
    // These values should be adjusted according to the specific environment
    private static final String URL = "jdbc:postgresql://localhost:5432/student_db";
    private static final String USERNAME = "aravindrao";
    private static final String PASSWORD = ""; // Use your PostgreSQL password

    private static DBConnectionManager instance = null;
    private Connection connection = null;

    private DBConnectionManager() {
        try {
            // Explicitly Load PostgreSQL Driver
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL Driver not found: " + e.getMessage());
        }
    }

    /**
     * Entry point to get the singleton instance of DBConnectionManager.
     */
    public static synchronized DBConnectionManager getInstance() {
        if (instance == null) {
            instance = new DBConnectionManager();
        }
        return instance;
    }

    /**
     * Establishes and returns a new SQL Connection.
     * Note: In production code, you should manage connection pools.
     */
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }
        return connection;
    }

    /**
     * Utility method to close connection.
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
