package com.hcl.jdbc_and_Servlet_crud_project.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.*;


import com.hcl.jdbc_and_Servlet_crud_project.connection.jdbcConnection;
import com.hcl.jdbc_and_Servlet_crud_project.dto.Product;
import com.mysql.cj.jdbc.CallableStatement;


public class ProductDao {
	
	

	/**
	 * save productDao(Product product)
	 */
	
	public  Product SaveProductDao(Product product) {
		
		Connection connection = jdbcConnection.getjdbcConnection();
		String insertProductQuery = "insert into product(id,name,color,price,mfd,exp) values (?,?,?,?,?,?)";
		
		PreparedStatement ps = null;
		
		try {
			
			ps = connection.prepareStatement(insertProductQuery);
			ps.setInt(1, product.getId());
			ps.setString(2, product.getName());
			ps.setString(3, product.getColor());
			ps.setDouble(4, product.getPrice());
			ps.setObject(5, product.getMfd());
			ps.setObject(6, product.getExp());
			
			int a = ps.executeUpdate();
			return a!=0? product:null;
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} 
		
		
	} 
	
	
	/**
	 * deleteProductByIdDao(int productId)
	 */
	public boolean deleteProductByIdDao(int productId) {

		Connection connection = jdbcConnection.getjdbcConnection();
		String delectProductByIdQuery = "delete from product where id=?";

		PreparedStatement ps = null;
		try {
			ps = connection.prepareStatement(delectProductByIdQuery);
			ps.setInt(1, productId);
			int a = ps.executeUpdate();
			return a != 0 ? true : false;
		} catch (SQLException e) {

			e.printStackTrace();
			return false;
		} finally {
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {

					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
		}
	}

	/*
	 * getProductByIDDao(int productId) return product;
	 */
	public Product getProductByIdDao(int productId) {
		Connection connection = jdbcConnection.getjdbcConnection();
		String displayProductByIdQuery = "select * from product where id=?";

		PreparedStatement ps = null;
		try {
			ps = connection.prepareStatement(displayProductByIdQuery);
			ps.setInt(1, productId);
			ResultSet set = ps.executeQuery();
			if (set.next()) {
				Product product = new Product();
				int id = set.getInt("id");
				String name = set.getString("name");
				String color = set.getString("color");
				double price = set.getDouble("price");
				LocalDate mfd = set.getDate("mfd").toLocalDate();
				LocalDate exp = set.getDate("exp").toLocalDate();

				product.SetId(id);
				product.SetName(name);
				product.SetColor(color);
				product.SetPrice(price);
				product.SetMfd(mfd);
				product.SetExp(exp);
				return product;
			}
			return null;

		} catch (SQLException e) {

			e.printStackTrace();
			return null;
		} finally {
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {

					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
		}
	}
	/*
	 * get
	 */

	
	public List<Product> getAllProductDetailIsDao() {
		Connection connection = jdbcConnection.getjdbcConnection();
		if (connection == null) {
			System.out.println(".............Please check database connection.... connection is not establish");
			return null;
		}
		String dispalayAllProductQuery = "select * from product";
		PreparedStatement ps = null;
		try {
			ps = connection.prepareStatement(dispalayAllProductQuery);
			ResultSet set = ps.executeQuery();
			List<Product> prods = new ArrayList<Product>();

			while (set.next()) {
				Product product = new Product();
				

				int id = set.getInt("id");
				String name = set.getString("name");
				String color = set.getString("color");
				double price = set.getDouble("price");
				LocalDate mfd = set.getDate("mfd").toLocalDate();
				LocalDate exp = set.getDate("exp").toLocalDate();

				product.SetId(id);
				product.SetName(name);
				product.SetColor(color);
				product.SetPrice(price);
				product.SetMfd(mfd);
				product.SetExp(exp);

				prods.add(product);
				

			}
			return prods;
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			if (ps != null) {
				try {
					ps.close();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
		}
	}
	
	public List<Product> saveMultipleProductDao(List<Product> products) {
		Connection connection = jdbcConnection.getjdbcConnection();
		String insertProductQuery = "insert into product(id,name,color,price,mfd,exp) values(?,?,?,?,?,?)";
		PreparedStatement ps = null;

		try {
           connection.setAutoCommit(false);
            ps = connection.prepareStatement(insertProductQuery);
			for (Product product : products) {
				ps.setInt(1, product.getId());
				ps.setString(2, product.getName());
				ps.setString(3, product.getColor());
				ps.setDouble(4, product.getPrice());
				ps.setObject(5, product.getMfd());
				ps.setObject(6, product.getExp());

				ps.addBatch();

				int[] result = ps.executeBatch();
				connection.commit();
				System.out.println(result.length);
				System.out.println("Data saved ");
				return products;
          }
		} catch (SQLException e) {
			System.out.println("Samething went Wrong");
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
		return null;

	}
	/*
	 * getProductByPriceDao(double price)
	 * 
	 * @return List<Product>
	 */

	public List<Product> getMultipleProductByPriceDao(double price) {

		Connection connection = jdbcConnection.getjdbcConnection();
		if (connection == null) {
			System.out.println(".............Please check database connection.... connection is not establish");
			return null;
		}

		CallableStatement cls = null;
		try {
			cls = (CallableStatement) connection.prepareCall("call getProductsByPrice(?)");
			cls.setDouble(1, price);

			ResultSet set = cls.executeQuery();
			List<Product> prods = new ArrayList<Product>();
			
			System.out.println("ResultSet object: " + set);


			while (set.next()) {
				Product product = new Product();
				System.out.println("Row found");


				int id = set.getInt("id");
				String name = set.getString("name");
				String color = set.getString("color");
				double price1 = set.getDouble("price");
				LocalDate mfd = set.getDate("mfd").toLocalDate();
				LocalDate exp = set.getDate("exp").toLocalDate();

				product.SetId(id);
				product.SetName(name);
				product.SetColor(color);
				product.SetPrice(price1);
				product.SetMfd(mfd);
				product.SetExp(exp);

				prods.add(product);

			}
			return prods; 
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		} finally {
			if (cls != null) {
				try {
					cls.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if(connection!=null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
					
				}
			}
		}

	}
	
	
	}