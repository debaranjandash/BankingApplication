package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import test.bean.BankBean;
import test.dao.RegisterDao;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Collect user input from form
        String uname = request.getParameter("uname");
        String password = request.getParameter("password");
        String address = request.getParameter("address");
        String phno = request.getParameter("phno");
        double amount = Double.parseDouble(request.getParameter("amount"));

        // Step 2: Create a BankBean object
        BankBean bankBean = new BankBean();
        bankBean.setUname(uname);
        bankBean.setPassword(password);
        bankBean.setAddress(address);
        bankBean.setPhno(phno);
        bankBean.setAmount(amount);

        // Step 3: Save data into database
        int result = RegisterDao.register(bankBean);

        // Step 4: Check result and act
        if (result > 0) {
            HttpSession session = request.getSession();
            session.setAttribute("user", bankBean);
            response.sendRedirect("login.jsp"); // After registration, go to login
        } else {
            request.setAttribute("error", "Registration failed. Try again!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
