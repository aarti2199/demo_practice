package com.ConnectionsWIthDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Collection;

public class DB_Connection {

	public static Connection getConnection() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/classMgtSystemUsingJDBCCollection",
					"root", "Root");
			return connection;
		} catch (Exception e) {
			System.out.println(e);
			return null;
		}
	}
	
}
