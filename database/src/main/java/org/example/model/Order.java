//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example.model;

public class Order {
    private int orderId;
    private int orderClientId;

    public Order() {

    }

    public Order(int orderId, int orderClientId) {
        this.orderId = orderId;
        this.orderClientId = orderClientId;
    }

    public int getOrderId() {
        return this.orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getClientId() {
        return this.orderClientId;
    }

    public void setClientId(int orderClientId) {
        this.orderClientId = orderClientId;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", orderClientId=" + orderClientId +
                '}';
    }
}
