package com.hcl.jdbc_and_Servlet_crud_project.controller;

import java.time.LocalDate;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;


public class InsertProductController {
	
	public static void main(String[] args) {
		
		ProductDao pd  = new ProductDao();
		Product p = new Product();
		
		p.SetId(1);
		p.SetName("bat");
		p.SetColor("blue");
		p.SetPrice(100);
		p.SetMfd(LocalDate.parse("2025-11-05"));
		p.SetExp(LocalDate.parse("2025-09-13"));
		
		Product p1 = pd.SaveProductDao(p);
		
		String  msg = p1!=null?"saved":"somthing wrong";
		
		System.out.println(msg);
		
		
		
		
		
	}
	
	

}