package com.hcl.jdbc_and_Servlet_crud_project.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@SuppressWarnings("serial")
public class Product  implements Serializable{
	
	private int id;
    private String name;
    private String color;
    private double price;
    private LocalDate mfd;
    private LocalDate exp;
    
    public Product() {
    	super();
    }
	
	
	public Product (int id, String name, String color, double price, LocalDate mfd, LocalDate exp) {
		
		this.id = id;
        this.name = name;
        this.color = color;
        this.price = price;
        this.mfd = mfd;
        this.exp = exp;
	}
	
	
	public void SetId(int id) {
		
		this.id = id;
		
	}
	public void SetName(String name) {
		this.name = name;
	}
	public void SetColor(String color) {
		this.color = color;
	}
	public void SetPrice(double price) {
		this.price = price;
	}
	public void SetMfd(LocalDate mfd) {
		this.mfd = mfd;
	}
	public void SetExp(LocalDate exp) {
		this.exp = exp;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getColor() {
		return color;
	}
	
	public double getPrice() {
		return price;
	}
	public LocalDate getMfd() {
		return mfd;
	}
	
	public LocalDate getExp() {
		return exp;
	}


	@Override
	public int hashCode() {
		return Objects.hash(color, exp, id, mfd, name, price);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(color, other.color) && Objects.equals(exp, other.exp) && id == other.id
				&& Objects.equals(mfd, other.mfd) && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price);
		
	}
	
	
	public String toString() {
		return "id  = "+ id+"name = "+name+"color = "+color+"price = "+price+"mfd = "+mfd+"exp = "+exp;
		
	}
	
	

}