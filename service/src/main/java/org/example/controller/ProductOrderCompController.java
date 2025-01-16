package org.example.controller;

import org.example.service.ProductOrderCompService;

public class ProductOrderCompController {
    private final ProductOrderCompService productOrderCompService;

    public void printClientInfo() {
        productOrderCompService.getALL();
    }

    public ProductOrderCompController(ProductOrderCompService productOrderCompService) {
        this.productOrderCompService = productOrderCompService;
    }

}
