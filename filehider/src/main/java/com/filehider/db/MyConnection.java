package com.filehider.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
	public static Connection connection;
	private static String url = "jdbc:mysql://127.0.0.1:3306/filehider";
	private static String user = "lucky";
	private static String password = "Order_Food@123";
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Connection succssesfull");
		return connection;
	}
	public static void closeConnection() {
		if(connection != null) {
			try {
				connection.close();
			}catch(SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

}
