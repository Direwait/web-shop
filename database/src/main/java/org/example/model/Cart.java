package org.example.model;

public class Cart {

    private int cartId;

    private int clientId;

    public Cart(int cartId, int clientId) {
        this.cartId = cartId;
        this.clientId = clientId;
    }

    public Cart() {

    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cartId=" + cartId +
                ", clientId=" + clientId +
                '}';
    }
}

