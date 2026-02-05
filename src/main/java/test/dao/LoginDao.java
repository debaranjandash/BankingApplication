package test.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import test.bean.BankBean;

public class LoginDao {

    public static BankBean validate(String uname, String password, int accno) {
        BankBean bankBean = null;

        try (Connection con = DBInfo.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM bankingapplicationaccounts WHERE account=? AND uname=? AND password=?")) {

            ps.setInt(1, accno);
            ps.setString(2, uname);
            ps.setString(3, password);

            ResultSet rs = ps.executeQuery();

            //  If user exists, populate BankBean object
            if (rs.next()) {
                bankBean = new BankBean();
                bankBean.setAccno(rs.getInt("account"));
                bankBean.setUname(rs.getString("uname"));
                bankBean.setPassword(rs.getString("password"));
                bankBean.setAmount(rs.getDouble("amount"));
                bankBean.setAddress(rs.getString("address"));
                bankBean.setPhno(rs.getString("phno"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bankBean;
    }
}
