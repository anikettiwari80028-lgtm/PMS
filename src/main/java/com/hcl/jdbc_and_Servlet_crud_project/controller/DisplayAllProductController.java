package com.hcl.jdbc_and_Servlet_crud_project.controller;

import java.util.List;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;

public class DisplayAllProductController {
	
	public static void main(String[] args) {
		List<Product> products = new ProductDao().getAllProductDetailIsDao();
		if (!products.isEmpty() && products != null) {
			for (Product product : products) {
				System.out.println(product);
				
		
				
			}
		}
	}

}