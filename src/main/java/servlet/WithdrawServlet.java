package servlet;



import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import test.bean.BankBean;
import test.dao.TransactionDao;

@SuppressWarnings("serial")
@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("bbean") == null) {
            req.setAttribute("msg", "Session expired. Please login again.");
            req.getRequestDispatcher("msg.jsp").forward(req, resp);
            return;
        }

        try {
            // Get the logged-in user details
            BankBean bbean = (BankBean) session.getAttribute("bbean");

            // Get withdrawal amount from form
            double amount = Double.parseDouble(req.getParameter("amount"));
            double currentBalance = bbean.getAmount();

            // Check sufficient balance
            if (amount <= 0) {
                req.setAttribute("msg", "Invalid amount. Please enter a positive value.");
                req.getRequestDispatcher("withdraw.jsp").forward(req, resp);
                return;
            }

            if (amount > currentBalance) {
                req.setAttribute("msg", "Insufficient balance. Transaction failed.");
                req.getRequestDispatcher("withdraw.jsp").forward(req, resp);
                return;
            }

            // Withdraw using DAO
            boolean status = TransactionDao.withdrawAmount(bbean.getAccno(), amount);

            if (status) {
                // Update current balance in session
                bbean.setAmount(currentBalance - amount);
                session.setAttribute("bbean", bbean);

                req.setAttribute("msg", + amount + " withdrawn successfully!");
                req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
            } else {
                req.setAttribute("msg", "Withdrawal failed. Please try again later.");
                req.getRequestDispatcher("withdraw.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("msg", "System error or invalid input.");
            req.getRequestDispatcher("withdraw.jsp").forward(req, resp);
        }
    }
}

