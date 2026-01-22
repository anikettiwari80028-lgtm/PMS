package com.hcl.jdbc_and_Servlet_crud_project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.hcl.jdbc_and_Servlet_crud_project.connection.jdbcConnection;
import com.hcl.jdbc_and_Servlet_crud_project.dto.User;

public class UserDao {
	
	public User saveUserDao(User user) {
		Connection connection = jdbcConnection.getjdbcConnection();
		String insertUserQuery = "insert into login(username,email,password) values(?,?,?)";
		PreparedStatement ps = null;

		try {
			ps = connection.prepareStatement(insertUserQuery);
			ps.setInt(1, user.getId());
			
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			

			int a = ps.executeUpdate();
			return a != 0 ? user : null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}