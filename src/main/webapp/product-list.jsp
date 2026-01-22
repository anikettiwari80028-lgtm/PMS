<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.hcl.jdbc_and_Servlet_crud_project.dao.ProductDao" %>
<%@ page import="com.hcl.jdbc_and_Servlet_crud_project.dto.Product" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product List</title>

<style>
*{
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body{
    min-height: 100vh;
    background: linear-gradient(135deg, #232526, #414345);
    padding: 40px;
}

.container{
    max-width: 1100px;
    margin: auto;
    background: #ffffff;
    padding: 25px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(0,0,0,0.25);
    animation: fadeIn 0.6s ease;
}

@keyframes fadeIn{
    from{ opacity: 0; transform: translateY(20px); }
    to{ opacity: 1; transform: translateY(0); }
}

.header{
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
}

.header h3{
    color: #333;
}

.header a{
    text-decoration: none;
    padding: 8px 14px;
    background: #4CAF50;
    color: white;
    border-radius: 6px;
    font-weight: 600;
    transition: 0.3s;
}

.header a:hover{
    background: #43a047;
}

table{
    width: 100%;
    border-collapse: collapse;
    overflow: hidden;
    border-radius: 10px;
}

th{
    background: #4e73df;
    color: white;
    text-transform: uppercase;
    font-size: 13px;
    letter-spacing: 0.6px;
}

th, td{
    padding: 12px;
    text-align: center;
}

tr:nth-child(even){
    background: #f2f6ff;
}

tr:hover{
    background: #e9efff;
}

.action-edit{
    color: #1565c0;
    font-weight: bold;
    text-decoration: none;
}

.action-delete{
    color: #c62828;
    font-weight: bold;
    text-decoration: none;
}

.action-edit:hover,
.action-delete:hover{
    text-decoration: underline;
}
</style>

</head>
<body>

<%
    ProductDao dao = new ProductDao();
    List<Product> products = dao.getAllProductDetailIsDao();
%>

<div class="container">

    <div class="header">
        <h3>Total Products = <%= products.size() %></h3>
        <a href="product.jsp">+ Add Product</a>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Color</th>
            <th>Price</th>
            <th>MFD</th>
            <th>EXP</th>
            <th colspan="2">Action</th>
        </tr>

        <%
            for (Product product : products) {
        %>
        <tr>
            <td><%= product.getId() %></td>
            <td><%= product.getName() %></td>
            <td><%= product.getColor() %></td>
            <td><%= product.getPrice() %></td>
            <td><%= product.getMfd() %></td>
            <td><%= product.getExp() %></td>

            <td>
                <a class="action-edit" href="edit?id=<%= product.getId() %>">EDIT</a>
            </td>
            <td>
                <a class="action-delete" href="delete?id=<%= product.getId() %>"
                   onclick="return confirm('Are you sure you want to delete this product?')">
                   DELETE
                </a>
            </td>
        </tr>
        <%
            }
        %>
    </table>

</div>

</body>
</html>
