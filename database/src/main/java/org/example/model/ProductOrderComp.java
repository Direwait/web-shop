//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.example.model;

public class ProductOrderComp {
    private int productId;
    private int orderId;
    private int quantity;

    public ProductOrderComp() {

    }

    public ProductOrderComp(int productOrderCompId, int orderId, int quantity) {
        this.productId = productOrderCompId;
        this.orderId = orderId;
        this.quantity = quantity;
    }

    public int getProductId() {
        return this.productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getOrderId() {
        return this.orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ProductOrderComp{" +
                "productOrderCompId=" + productId +
                ", orderId=" + orderId +
                ", quantity=" + quantity +
                '}';
    }
}

