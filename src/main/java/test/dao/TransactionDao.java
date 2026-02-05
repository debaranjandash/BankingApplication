package test.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import test.model.Transaction;

public class TransactionDao {
    public static List<Transaction> getHistory(int accno) {
        List<Transaction> list = new ArrayList<>();
        try (Connection con = DBInfo.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM transactions WHERE accno=? ORDER BY date DESC");
            ps.setInt(1, accno);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(
                    rs.getInt("transId"),
                    rs.getInt("accno"),
                    rs.getString("type"),
                    rs.getDouble("amount"),
                    rs.getDate("date")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

	public static boolean depositAmount(int accno, double amount) {
		// TODO Auto-generated method stub
		return false;
	}

	public static boolean withdrawAmount(int accno, double amount) {
		// TODO Auto-generated method stub
		return false;
	}

	public static double getBalance(int accno) {
		// TODO Auto-generated method stub
		return 0;
	}

	public static List<Transaction> getTransactionHistory(int accno) {
		// TODO Auto-generated method stub
		return null;
	}
}