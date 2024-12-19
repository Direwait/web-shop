//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package model;

public class Transaction {
    private int transactionId;
    private int orderId;
    private String transactionDate;
    private int transactionAmount;
    private int transactionPoints;

    public Transaction() {

    }

    public Transaction(int transactionId, int orderId, String transactionDate, int transactionAmount, int transactionPoints) {
        this.transactionId = transactionId;
        this.orderId = orderId;
        this.transactionDate = transactionDate;
        this.transactionAmount = transactionAmount;
        this.transactionPoints = transactionPoints;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public int getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(int transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public int getTransactionPoints() {
        return transactionPoints;
    }

    public void setTransactionPoints(int transactionPoints) {
        this.transactionPoints = transactionPoints;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", orderId=" + orderId +
                ", transactionDate='" + transactionDate + '\'' +
                ", transactionAmount=" + transactionAmount +
                ", transactionPoints=" + transactionPoints +
                '}';
    }
}
