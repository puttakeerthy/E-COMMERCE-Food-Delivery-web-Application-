package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = System.getenv("DB_URL");
    private static final String USERNAME =  System.getenv("DB_USERNAME");
    private static final String PASSWORD =  System.getenv("DB_PASSWORD");


    // Avoid static connection reuse across threads
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load PostgreSQL driver explicitly (optional in JDBC 4+)
            Class.forName("org.postgresql.Driver");

            // Establish connection
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ PostgreSQL connection established.");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        } 
        
            catch (SQLException e) {
            System.err.println("❌ Failed to connect to PostgreSQL.");
            e.printStackTrace();
        }
        return con;
    }
}