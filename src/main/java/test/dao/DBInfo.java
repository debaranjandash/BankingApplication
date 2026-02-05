package test.dao;
import java.sql.*;

public class DBInfo {
    private static Connection con;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hdfcbankdb", "root", "yourpassword");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
