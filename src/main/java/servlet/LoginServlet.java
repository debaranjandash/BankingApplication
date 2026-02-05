package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import test.bean.BankBean;
import test.dao.LoginDao;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Step 1: Get user input from login form
            int accno = Integer.parseInt(request.getParameter("accno"));
            String uname = request.getParameter("uname");
            String password = request.getParameter("password");

            // Step 2: Call DAO to validate credentials
            BankBean user = LoginDao.validate(uname, password, accno);

            // Step 3: Check if user exists
            if (user != null) {
                // Login successful
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setMaxInactiveInterval(30 * 60); // Session valid for 30 minutes

                // Redirect to dashboard
                response.sendRedirect("dashboard.jsp");

            } else {
                //  Login failed
                request.setAttribute("error", "Invalid Account Number, Username or Password!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (NumberFormatException e) {
            // If account number is not a number
            request.setAttribute("error", "Please enter a valid Account Number!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Internal Server Error! Please try again later.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
