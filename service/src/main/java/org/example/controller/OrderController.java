package org.example.controller;

import org.example.service.OrderService;

public class OrderController {
    private final OrderService orderService;

    public void printClientInfo() {
        orderService.getALL();
    }

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

}
