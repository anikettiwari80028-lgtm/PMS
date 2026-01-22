package com.hcl.jdbc_and_Servlet_crud_project.controller;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;

public class DeleteProductByIdController {
	
public static void main(String[] args) {
		
		ProductDao dao = new ProductDao();
		
		boolean b = dao.deleteProductByIdDao(1);
		
		String msg = b ? "Delete" : "given id is not found or samthing wrong";
		System.out.println(msg);
	}
	
//	hello 
	
}