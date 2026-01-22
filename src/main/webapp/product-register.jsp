<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Registration</title>

<style>
*{
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body{
    min-height: 100vh;
    background: linear-gradient(135deg, #43cea2, #185a9d);
    display: flex;
    justify-content: center;
    align-items: center;
}

.container{
    width: 420px;
    background: #ffffff;
    padding: 30px;
    border-radius: 12px;
    box-shadow: 0 15px 30px rgba(0,0,0,0.25);
    animation: fadeIn 0.7s ease;
}

@keyframes fadeIn{
    from{ opacity: 0; transform: scale(0.95); }
    to{ opacity: 1; transform: scale(1); }
}

.container h2{
    text-align: center;
    margin-bottom: 22px;
    color: #333;
    letter-spacing: 0.5px;
}

label{
    font-size: 14px;
    font-weight: 600;
    color: #555;
}

input{
    width: 100%;
    padding: 10px;
    margin: 6px 0 16px 0;
    border: 1px solid #ccc;
    border-radius: 6px;
    font-size: 14px;
    transition: 0.3s;
}

input:focus{
    border-color: #43cea2;
    outline: none;
    box-shadow: 0 0 6px rgba(67,206,162,0.4);
}

input[type="submit"]{
    background: linear-gradient(135deg, #43cea2, #185a9d);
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
</style>

</head>
<body>

<div class="container">
    <h2>Product Registration</h2>

    <form action="productregister" method="get">

        <label>Product ID</label>
        <input type="text" placeholder="Enter product id" name="id" required>

        <label>Product Name</label>
        <input type="text" placeholder="Enter product name" name="name" required>

        <label>Product Color</label>
        <input type="text" placeholder="Enter product color" name="color" required>

        <label>Product Price</label>
        <input type="text" placeholder="Enter product price" name="price" required>

        <label>Manufacture Date</label>
        <input type="date" name="mfd" required>

        <label>Expiry Date</label>
        <input type="date" name="expd" required>

        <input type="submit" value="Register Product">

    </form>
</div>

</body>
</html>
