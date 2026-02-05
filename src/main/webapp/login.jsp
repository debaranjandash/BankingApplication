<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome to HDFC Banking Application</title>

    <link rel="stylesheet" href="css/style.css">
    <script src="js/validate.js"></script>
</head>
<body>

    <!-- Header -->
    <header>
        <div class="header-container">
            <img src="images/logo.jpg" alt="HDFC Bank Logo" class="logo">
            <div class="header-text">
                <h1>HDFC Bank</h1>
                <p>Welcome to Secure Online Banking</p>
            </div>
        </div>
    </header>

    <!-- Login Form -->
    <main>
        <section class="form-container">
            <h2>Customer Login</h2>

            <!-- Display Message (if any) -->
            <%
                String msg = request.getParameter("message");
                if (msg != null) {
            %>
                <p class="message"><%= msg %></p>
            <% } %>

            <form action="login" method="post" onsubmit="return validateLoginForm();">
                <div class="form-group">
                    <label>Username:</label>
                    <input type="text" id="username" name="uname" placeholder="Enter Username">
                </div>

                <div class="form-group">
                    <label>Password:</label>
                    <input type="password" id="password" name="password" placeholder="Enter Password">
                </div>

                <div class="form-group">
                    <button type="submit" class="btn">Login</button>
                </div>

                <p>Don't have an account? <a href="register.jsp">Register Here</a></p>
            </form>
        </section>
    </main>

    <!-- Footer -->
    <footer>
        <p>&copy; 2025 HDFC Bank | Online Banking System</p>
    </footer>

</body>
</html>
