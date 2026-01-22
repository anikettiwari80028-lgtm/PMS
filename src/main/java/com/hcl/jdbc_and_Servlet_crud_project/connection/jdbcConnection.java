package com.hcl.jdbc_and_Servlet_crud_project.connection;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcConnection {

	public static Connection getjdbcConnection() {

		try {

			String url = "jdbc:mysql://localhost:3306/college";

			String username = "root";

			String password = "root";
			Driver driver = new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			Connection connection = DriverManager.getConnection(url, username, password);

			return connection;

		} catch (SQLException e) {

			e.printStackTrace();

			return null;
		}

	}

}