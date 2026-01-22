package com.hcl.jdbc_and_Servlet_crud_project.controller;

import java.io.IOException;
import java.sql.*;
import java.util.List;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/college";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                 PreparedStatement ps = con.prepareStatement(
                         "SELECT * FROM login WHERE username=? AND password=?")) {

                ps.setString(1, username);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        // Login success → get products
                        ProductDao dao = new ProductDao();
                        List<Product> products = dao.getAllProductDetailIsDao();

                        request.setAttribute("products", products);
                        request.setAttribute("username", username);
                        request.getRequestDispatcher("product-list.jsp").forward(request, response);

                    } else {
                        request.setAttribute("errorMessage", "Invalid Username/Password!");
                        request.getRequestDispatcher("login.jsp").forward(request, response);
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException("Database error", e);
        }
    }
}