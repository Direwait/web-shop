package org.example.controller;

import org.example.service.ProductService;

public class ProductController {
    private final ProductService productService;

    public void printClientInfo() {
        productService.getALL();
    }

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

}
