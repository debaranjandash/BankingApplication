package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import test.bean.BankBean;
import test.dao.TransactionDao;

@WebServlet("/balance")
public class BalanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L; // explicit serial version

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
              throws ServletException, IOException {

        // Get existing session; do NOT create a new one
        HttpSession session = req.getSession(false);

        if (session == null) {
            // No session exists → redirect to login with message
            req.setAttribute("msg", "Session expired. Please login again.");
            req.getRequestDispatcher("msg.jsp").forward(req, resp);
            return;
        }

        // Retrieve BankBean from session
        BankBean bbean = (BankBean) session.getAttribute("bbean");

        if (bbean == null) {
            // Session exists but user not logged in
            req.setAttribute("msg", "Please login to access your balance.");
            req.getRequestDispatcher("msg.jsp").forward(req, resp);
            return;
        }

        try {
            // Fetch the latest balance from DB
            double updatedBalance = TransactionDao.getBalance(bbean.getAccno());

            // Update the BankBean in session
            bbean.setAmount(updatedBalance);
            session.setAttribute("bbean", bbean);

            // Forward balance to JSP
            req.setAttribute("balance", updatedBalance);
            req.getRequestDispatcher("balance.jsp").forward(req, resp);

        } catch (Exception e) {
            // Log the error for debugging
            e.printStackTrace();

            // Show user-friendly error message
            req.setAttribute("msg", "Error fetching balance. Please try again later.");
            req.getRequestDispatcher("msg.jsp").forward(req, resp);
        }
    }
}
