package org.example.controller;

import org.example.service.CartItemService;

public class CartItemController {
    private final CartItemService cartItemService;

    public void printClientInfo() {
        cartItemService.getALL();
    }

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }
}
