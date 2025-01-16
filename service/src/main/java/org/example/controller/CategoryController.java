package org.example.controller;

import org.example.service.CategoryService;


public class CategoryController {
    private final CategoryService categoryService;

    public void printClientInfo() {
        categoryService.getALL();
    }

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
}
