package test.dao;
import java.sql.*;
import test.bean.BankBean;

public class RegisterDao {
    public static int register(BankBean bean) {
        int status = 0;
        try (Connection con = DBInfo.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO accounts(uname,password,address,phno,amount) VALUES(?,?,?,?,?)");
            ps.setString(1, bean.getUname());
            ps.setString(2, bean.getPassword());
            ps.setString(3, bean.getAddress());
            ps.setString(4, bean.getPhno());
            ps.setDouble(5, bean.getAmount());
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
