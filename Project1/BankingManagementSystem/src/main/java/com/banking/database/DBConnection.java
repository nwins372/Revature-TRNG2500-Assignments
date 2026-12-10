package com.banking.database;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public Connection getConnection() throws SQLException {
        try {
            Properties props = new Properties();
            props.load(new FileInputStream("src/main/resources/db.properties"));

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password");

            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        DBConnection db = new DBConnection();
        Connection conn;
		try {
			conn = db.getConnection();
			System.out.println("Connected!");
			System.out.println(conn);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
            
        
    }
}