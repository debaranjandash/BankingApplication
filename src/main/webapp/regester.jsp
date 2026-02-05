<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>HDFC Online Banking - Register</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            text-align: center;
            margin: 0;
            padding: 0;
        }
        .container {
            width: 400px;
            margin: 50px auto;
            padding: 30px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px #aaa;
        }
        h2 {
            color: #004080;
        }
        form input[type=text], 
        form input[type=password], 
        form input[type=number] {
            width: 90%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        form input[type=submit] {
            width: 95%;
            padding: 10px;
            background-color: #004080;
            color: white;
            font-weight: bold;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        form input[type=submit]:hover {
            background-color: #0066cc;
        }
        .back-link {
            margin-top: 15px;
            display: block;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Register New Account</h2>
    
    <!-- Registration Form -->
    <form action="register" method="post">
        <input type="text" name="uname" placeholder="Username" required><br>
        <input type="password" name="password" placeholder="Password" required><br>
        <input type="text" name="address" placeholder="Address" required><br>
        <input type="text" name="phno" placeholder="Phone Number" required><br>
        <input type="number" name="amount" placeholder="Initial Deposit" required><br>
        <input type="submit" value="Register">
    </form>
    
    <a href="index.jsp" class="back-link">Back to Home</a>
</div>

</body>
</html>
