<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="test.bean.BankBean" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>HDFC Online Banking - Dashboard</title>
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
            width: 600px;
            margin: 50px auto;
            padding: 30px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px #aaa;
            text-align: center;
        }
        .container a {
            display: block;
            margin: 15px 0;
            padding: 10px;
            background-color: #004080;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
        }
        .container a:hover {
            background-color: #0066cc;
        }
        .welcome-msg {
            margin-bottom: 30px;
            font-size: 18px;
            color: #004080;
        }
    </style>
</head>
<body>

<%
    // Get logged-in user from session
    BankBean user = (BankBean) session.getAttribute("user");
    if (user == null) {
        // If no user in session, redirect to login
        response.sendRedirect("login.jsp");
        return;
    }
%>

<header>
    <h1>HDFC Online Banking</h1>
</header>

<div class="container">
    <div class="welcome-msg">
        Welcome, <b><%= user.getUname() %></b>! Your Account Number: <b><%= user.getAccno() %></b>
    </div>

    <!-- Dashboard Links -->
    <a href="deposit.jsp">Deposit Money</a>
    <a href="withdraw.jsp">Withdraw Money</a>
    <a href="checkbalance">Check Balance</a>
    <a href="transactions.jsp">Transaction History</a>
    <a href="logout" style="background-color:#cc0000;">Logout</a>
</div>

</body>
</html>
