package com.library.core;
import java.sql.*;

public class DatabaseHelper {
    public static Connection getConnection() throws SQLException {
        // ENSURE MYSQL CONNECTOR JAR IS ADDED TO LIBRARIES
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/library_db", "root", "");
    }
}