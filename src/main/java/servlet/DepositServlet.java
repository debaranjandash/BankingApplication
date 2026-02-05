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
@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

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
            // Retrieve current user object
            BankBean bbean = (BankBean) session.getAttribute("bbean");

            // Get amount from form
            double amount = Double.parseDouble(req.getParameter("amount"));

            // Call DAO to update balance
            boolean status = TransactionDao.depositAmount(bbean.getAccno(), amount);

            if (status) {
                // Update session balance
                bbean.setAmount(bbean.getAmount() + amount);
                session.setAttribute("bbean", bbean);

                req.setAttribute("msg",+ amount + " deposited successfully!");
                req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
            } else {
                req.setAttribute("msg", "Deposit failed. Please try again.");
                req.getRequestDispatcher("deposit.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("msg", "Invalid amount or system error.");
            req.getRequestDispatcher("deposit.jsp").forward(req, resp);
        }
    }
}
