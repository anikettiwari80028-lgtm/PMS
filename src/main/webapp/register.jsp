<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>

<style>
*{
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body{
    min-height: 100vh;
    background: linear-gradient(135deg, #667eea, #764ba2);
    display: flex;
    justify-content: center;
    align-items: center;
}

.container{
    width: 380px;
    background: #ffffff;
    padding: 30px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(0,0,0,0.25);
    animation: slideUp 0.7s ease;
}

@keyframes slideUp{
    from{ transform: translateY(40px); opacity: 0; }
    to{ transform: translateY(0); opacity: 1; }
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
    border-color: #667eea;
    outline: none;
    box-shadow: 0 0 6px rgba(102,126,234,0.4);
}

button{
    width: 100%;
    padding: 11px;
    border: none;
    border-radius: 6px;
    background: linear-gradient(135deg, #667eea, #764ba2);
    color: white;
    font-size: 16px;
    font-weight: bold;
    cursor: pointer;
    transition: 0.3s;
}

button:hover{
    opacity: 0.9;
    transform: translateY(-1px);
}

.message{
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
    color: #667eea;
    font-weight: bold;
}

a:hover{
    text-decoration: underline;
}
</style>

</head>
<body>

<div class="container">
    <h2>User Registration</h2>

    <% String message = (String) request.getAttribute("message");
       if (message != null) { %>
       <div class="message"><%= message %></div>
    <% } %>

    <form action="register" method="post">
        <label>Username</label>
        <input type="text" name="username" placeholder="Enter username" required>

        <label>Email</label>
        <input type="email" name="email" placeholder="Enter email" required>

        <label>Password</label>
        <input type="password" name="password" placeholder="Enter password" required autocomplete="off">

        <button type="submit">Register</button>
    </form>

    <p>Already have an account? <a href="login.jsp">Login</a></p>
</div>

</body>
</html>
