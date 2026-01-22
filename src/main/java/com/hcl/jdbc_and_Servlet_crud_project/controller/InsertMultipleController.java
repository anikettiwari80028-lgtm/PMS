package com.hcl.jdbc_and_Servlet_crud_project.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;

public class InsertMultipleController {

	public static void main(String[] args) {
		ProductDao dao = new ProductDao();

		Product product1 = new Product();

		product1.SetId(5);
		product1.SetName("copy");
		product1.SetColor("skyBlue");
		product1.SetPrice(30);
		product1.SetMfd(LocalDate.parse("2025-10-02"));
		product1.SetExp(LocalDate.parse("2025-08-30"));

		Product product2 = new Product();

		product2.SetId(6);
		product2.SetName("charger");
		product2.SetColor("black");
		product2.SetPrice(600);
		product2.SetMfd(LocalDate.parse("2025-06-02"));
		product2.SetExp(LocalDate.parse("2025-07-30"));

		Product product3 = new Product();

		product3.SetId(7);
		product3.SetName("bag");
		product3.SetColor("orange");
		product3.SetPrice(700);
		product3.SetMfd(LocalDate.parse("2025-03-02"));
		product3.SetExp(LocalDate.parse("2025-02-25"));

		List<Product> products = new ArrayList<Product>(Arrays.asList(product1, product2, product3));
		dao.saveMultipleProductDao(products);
	}

}