<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="test.bean.BankBean" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>HDFC Online Banking - Withdraw</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            margin: 0;
            padding: 0;
        }
        header {
            background-color: #004080;
            color: white;
            padding: 20px;
            text-align: center;
        }
        .container {
            width: 400px;
            margin: 50px auto;
            padding: 30px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px #aaa;
            text-align: center;
        }
        h2 {
            color: #004080;
        }
        form input[type=number] {
            width: 90%;
            padding: 10px;
            margin: 15px 0;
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
            color: #004080;
            text-decoration: none;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<%
    // Check if user is logged in
    BankBean user = (BankBean) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<header>
    <h1>HDFC Online Banking</h1>
</header>

<div class="container">
    <h2>Withdraw Money</h2>
    <p>Account Number: <b><%= user.getAccno() %></b></p>
    
    <!-- Withdraw Form -->
    <form action="withdraw" method="post">
        <input type="number" name="amount" placeholder="Enter amount to withdraw" min="1" required>
        <input type="submit" value="Withdraw">
    </form>
    
    <a href="dashboard.jsp" class="back-link">Back to Dashboard</a>
</div>

</body>
</html>
