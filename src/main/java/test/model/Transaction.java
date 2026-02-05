package test.model;
import java.util.Date;

public class Transaction {
    private int transId;
    private int accno;
    private String type;
    private double amount;
    private Date date;

    public Transaction(int transId, int accno, String type, double amount, Date date) {
        this.transId = transId;
        this.accno = accno;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public int getTransId() { return transId; }
    public int getAccno() { return accno; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public Date getDate() { return date; }
}
