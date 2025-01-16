package org.example.controller;

import org.example.service.CartService;


public class CartController {
    private final CartService cartService;

    public void printClientInfo() {
        cartService.getALL();
    }

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }
}