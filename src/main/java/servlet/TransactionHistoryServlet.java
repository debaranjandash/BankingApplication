package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import test.bean.BankBean;
import test.model.Transaction;
import test.dao.TransactionDao;

@SuppressWarnings("serial")
@WebServlet("/transactions")
public class TransactionHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("bbean") == null) {
            req.setAttribute("msg", "Session expired. Please login again.");
            req.getRequestDispatcher("msg.jsp").forward(req, resp);
            return;
        }

        try {
            BankBean bbean = (BankBean) session.getAttribute("bbean");
            int accno = bbean.getAccno();

            // Get list of transactions for this account
            List<Transaction> transactionList = TransactionDao.getTransactionHistory(accno);

            req.setAttribute("transactions", transactionList);
            req.getRequestDispatcher("transactions.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("msg", "Error fetching transaction history. Please try again later.");
            req.getRequestDispatcher("msg.jsp").forward(req, resp);
        }
    }
}
