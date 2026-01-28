package com.example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQLJDBCConnection {
    
    // ========== DATABASE CONFIGURATION - MODIFY THESE VALUES ==========
    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String DB_USER = "root";           // Change to your MySQL username
    private static final String DB_PASSWORD = "NamanVyas1585";      // Change to your MySQL password
    // ==================================================================
    
    public static void main(String[] args) {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL Driver loaded successfully!");
            
            // Establish connection
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Connection established successfully!");
            
            // Create a statement
            statement = connection.createStatement();
            
            // Example: Create a table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(100) UNIQUE)";
            statement.executeUpdate(createTableSQL);
            System.out.println("Table created or already exists!");
            
            // Example: Insert data
            String insertSQL = "INSERT INTO users (name, email) VALUES ('John Doe', 'john@example.com')";
            int rowsInserted = statement.executeUpdate(insertSQL);
            System.out.println(rowsInserted + " row(s) inserted!");
            
            // Example: Query data
            String selectSQL = "SELECT * FROM users";
            resultSet = statement.executeQuery(selectSQL);
            
            System.out.println("\nData from database:");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String email = resultSet.getString("email");
                System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
            }
            
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found!");
            System.out.println("Please ensure MySQL Connector/J JAR file is in the classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection or operation failed!");
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
                System.out.println("\nConnection closed!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
