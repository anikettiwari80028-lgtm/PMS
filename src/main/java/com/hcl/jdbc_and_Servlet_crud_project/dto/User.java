package com.hcl.jdbc_and_Servlet_crud_project.dto;


import java.io.Serializable;
import java.util.Objects;

@SuppressWarnings("serial")
public class User  implements Serializable{
	
	private int id;
	
	private String email;
	private String password;
	
	
	public User(int id,String email,String password){
		
		this.id= id;
		
		this.email = email;
		this.password = password;
		
	}
	
	public User(){
		
	}
	
	
	

	@Override
	public String toString() {
		return "user [id=" + id +  ", email=" + email + ", password=" + password 
				+ "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	

	

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	
	

	@Override
	public int hashCode() {
		return Objects.hash( email, id, password);
	}
	
	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return  Objects.equals(email, other.email) && id == other.id
				 && Objects.equals(password, other.password);
		
	}
	
	
	
	
	

}