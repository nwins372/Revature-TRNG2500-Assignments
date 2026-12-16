package com.banking.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

	public Connection getConnection() throws SQLException {
	    Properties props = new Properties();
	    try (InputStream in = DBConnection.class.getClassLoader()
	            .getResourceAsStream("db.properties")) {
	        if (in == null) {
	            throw new SQLException("db.properties not found on classpath");
	        }
	        props.load(in);
	    } catch (IOException e) {
	        throw new SQLException("Could not load db.properties", e);
	    }
	    String url = props.getProperty("db.url");
	    String user = props.getProperty("db.user");
	    String pass = props.getProperty("db.password");
	    return DriverManager.getConnection(url, user, pass);
	}
    
}