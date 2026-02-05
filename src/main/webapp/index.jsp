<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>HDFC Online Banking</title>
    <!-- Link to your CSS -->
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            text-align: center;
            margin: 0;
            padding: 0;
        }
        header {
            background-color: #004080;
            color: white;
            padding: 20px 0;
        }
        header img {
            vertical-align: middle;
        }
        nav a {
            margin: 0 15px;
            text-decoration: none;
            color: #004080;
            font-weight: bold;
        }
        nav a:hover {
            text-decoration: underline;
        }
        .container {
            padding: 50px;
        }
    </style>
</head>
<body>

<header>
    <!-- Bank Logo -->
    <img src="images/logo.jpg" alt="Bank Logo" width="150" height="70">
    <h1>HDFC Online Banking</h1>
</header>

<div class="container">
    <h2>Welcome to HDFC Online Banking</h2>
    <p>Secure, Fast, and Reliable Banking at Your Fingertips</p>

    <!-- Navigation Links -->
    <nav>
        <a href="login.jsp">Login</a>
        <a href="register.jsp">Register</a>
    </nav>

    <!-- Optional Banner Image -->
    <div style="margin-top:30px;">
        <img src="images/banner.jpg" alt="Bank Banner" width="600" height="200">
    </div>
</div>

</body>
</html>
