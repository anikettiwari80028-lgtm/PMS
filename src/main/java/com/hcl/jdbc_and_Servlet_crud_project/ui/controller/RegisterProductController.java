package com.hcl.jdbc_and_Servlet_crud_project.ui.controller;

import java.io.IOException;
import java.time.LocalDate;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/productregister")
public class RegisterProductController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Simply forward to the product registration form JSP
        req.getRequestDispatcher("product-register.jsp").forward(req, resp);
        
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            // 1️⃣ Get form data safely
            String idParam = req.getParameter("id");
            String name = req.getParameter("name");
            String color = req.getParameter("color");
            String priceParam = req.getParameter("price");
            String mfdParam = req.getParameter("mfd");
            String expParam = req.getParameter("expd");

            if (idParam == null || priceParam == null || mfdParam == null || expParam == null
                    || name == null || color == null || name.isEmpty() || color.isEmpty()) {
                resp.getWriter().write("All fields are required.");
                return;
            }

            int id = Integer.parseInt(idParam);
            double price = Double.parseDouble(priceParam);
            LocalDate mfd = LocalDate.parse(mfdParam);
            LocalDate exp = LocalDate.parse(expParam);

            // 2️⃣ Create Product object
            Product product = new Product();
            product.SetId(id);
            product.SetName(name);
            product.SetColor(color);
            product.SetPrice(price);
            product.SetMfd(mfd);
            product.SetExp(exp);

            // 3️⃣ Save using DAO
            ProductDao productDao = new ProductDao();
            Product savedProduct = productDao.SaveProductDao(product);

            // 4️⃣ Redirect or show error
            if (savedProduct != null) {
                resp.sendRedirect("product-list.jsp");
            } else {
                resp.getWriter().write("Something went wrong or duplicate ID.");
            }

        } catch (NumberFormatException e) {
            resp.getWriter().write("Invalid number format for ID or price.");
        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().write("Server error: " + e.getMessage());
        }
    }
}