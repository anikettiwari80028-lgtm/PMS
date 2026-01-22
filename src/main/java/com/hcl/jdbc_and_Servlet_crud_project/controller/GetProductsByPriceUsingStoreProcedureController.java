package com.hcl.jdbc_and_Servlet_crud_project.controller;

import java.util.*;

import com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;

public class GetProductsByPriceUsingStoreProcedureController {
	
	public static void main(String[] args) {

	    List<Product> products =
	            new ProductDao().getMultipleProductByPriceDao(100);

	    if (products != null && !products.isEmpty()) {
	        products.forEach(System.out::println);
	    } else {
	        System.out.println("No products found");
	    }
	}

	
}