package com.hcl.jdbc_and_Servlet_crud_project.controller;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;

public class DisplayProductByIdController {
	
	public static void main(String[] args) {
		ProductDao dao = new ProductDao();
		Product product = dao.getProductByIdDao(1);
		if (product != null) {
			System.out.println(product);
		} else {
			System.out.println("check your code or given code are not found");
		}
	}

}