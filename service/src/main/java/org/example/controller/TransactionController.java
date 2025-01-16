package org.example.controller;

import org.example.service.TransactionService;

public class TransactionController {
    private final TransactionService transactionService;

    public void printClientInfo() {
        transactionService.getALL();
    }

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

}
