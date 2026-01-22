package com.hcl.jdbc_and_Servlet_crud_project.controller; // change to your package name

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	// 1️⃣ Database connection info
	private static final String DB_URL = "jdbc:mysql://localhost:3306/college";
	private static final String DB_USER = "root"; // your MySQL username
	private static final String DB_PASSWORD = "root"; // your MySQL password

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 2️⃣ Get form parameters
		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		// 3️⃣ Basic validation
		if (username == null || email == null || password == null || username.isEmpty() || email.isEmpty()
				|| password.isEmpty()) {
			request.setAttribute("message", "All fields are required!");
			request.getRequestDispatcher("register.jsp").forward(request, response);
			return;
		}

		try {
			// 4️⃣ Load JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// 5️⃣ Connect to MySQL
			try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {

				// 6️⃣ Check if username or email already exists
				String checkQuery = "SELECT * FROM login WHERE username = ? OR email = ?";
				try (PreparedStatement psCheck = conn.prepareStatement(checkQuery)) {
					psCheck.setString(1, username);
					psCheck.setString(2, email);

					try (ResultSet rs = psCheck.executeQuery()) {
						if (rs.next()) {
							request.setAttribute("message", "Username or Email already exists!");
							request.getRequestDispatcher("register.jsp").forward(request, response);
							return; // Important: stop further execution
						}
					}
				}

				// 7️⃣ Insert new user
				String insertQuery = "INSERT INTO login (username, email, password) VALUES (?, ?, ?)";
				try (PreparedStatement psInsert = conn.prepareStatement(insertQuery)) {
					psInsert.setString(1, username);
					psInsert.setString(2, email);
					psInsert.setString(3, password); // ⚠️ Hash passwords in production
					psInsert.executeUpdate();
				}

				// 8️⃣ Success message
				request.setAttribute("message", "Registration successful! You can now login.");
				request.getRequestDispatcher("login.jsp").forward(request, response);

			}

		} catch (Exception e) {
			e.printStackTrace(); // prints error in Tomcat logs
			request.setAttribute("message", "Error: " + e.getMessage());
			request.getRequestDispatcher("register.jsp").forward(request, response);
		}
	}
}