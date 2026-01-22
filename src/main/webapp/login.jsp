<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
*{
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body{
    min-height: 100vh;
    background: linear-gradient(135deg, #2193b0, #6dd5ed);
    display: flex;
    justify-content: center;
    align-items: center;
}

.container{
    width: 360px;
    background: #ffffff;
    padding: 30px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(0,0,0,0.25);
    animation: slideIn 0.6s ease;
}

@keyframes slideIn{
    from{ opacity: 0; transform: translateY(30px); }
    to{ opacity: 1; transform: translateY(0); }
}

.container h2{
    text-align: center;
    margin-bottom: 20px;
    color: #333;
}

label{
    font-size: 14px;
    font-weight: 600;
    color: #555;
}

input{
    width: 100%;
    padding: 10px;
    margin: 6px 0 14px 0;
    border: 1px solid #ccc;
    border-radius: 6px;
    font-size: 14px;
    transition: 0.3s;
}

input:focus{
    border-color: #2193b0;
    outline: none;
    box-shadow: 0 0 6px rgba(33,147,176,0.4);
}

input[type="submit"]{
    background: linear-gradient(135deg, #2193b0, #6dd5ed);
    border: none;
    color: white;
    font-size: 16px;
    font-weight: bold;
    cursor: pointer;
    padding: 12px;
    border-radius: 6px;
    transition: 0.3s;
}

input[type="submit"]:hover{
    opacity: 0.9;
    transform: translateY(-1px);
}

.error{
    background: #ffe0e0;
    color: #c62828;
    padding: 8px;
    border-radius: 6px;
    text-align: center;
    margin-bottom: 12px;
    font-size: 14px;
}

p{
    text-align: center;
    margin-top: 15px;
    font-size: 14px;
}

a{
    text-decoration: none;
    color: #2193b0;
    font-weight: bold;
}

a:hover{
    text-decoration: underline;
}
</style>

</head>
<body>

<div class="container">
    <h2>Login</h2>

    <% String error = (String) request.getAttribute("errorMessage");
       if (error != null) { %>
       <div class="error"><%= error %></div>
    <% } %>

    <form action="login" method="post">

        <label>Username</label>
        <input type="text" name="username" placeholder="Enter username" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Enter password" required>

        <input type="submit" value="Login">

    </form>

    <p>Don't have an account? <a href="register.jsp">Register</a></p>
</div>

</body>
</html>
