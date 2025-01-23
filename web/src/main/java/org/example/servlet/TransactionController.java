package org.example.servlet;

import jakarta.validation.Valid;
import org.example.model.Client;
import org.example.model.Transaction;
import org.example.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RequestMapping("/transaction")
@Controller
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @RequestMapping("/readTransaction")
    public String displayList(Model model) {
        refreshList(model);
        return "transaction/transaction-list";
    }
    private void refreshList(Model model) {
        List<Transaction> list = transactionService.getTransactionDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }
    @GetMapping("/readTransaction/create")
    public String create(@Valid @ModelAttribute("transaction") Transaction transaction) throws SQLException {
        transactionService.getTransactionDAOImpl().create(transaction);
        return "transaction/transaction-list";
    }
    @PostMapping
    public String createTransaction(Model model){
        model.addAttribute("transaction", new Transaction());
        return "transaction/create";
    }

    @PostMapping("/readTransaction/edit/{id}")
    public String update(@Valid @ModelAttribute("transaction") Transaction transaction, @PathVariable("id") int id) {
        transactionService.getTransactionDAOImpl().update(transaction,id);
        return "transaction/transaction-list";
    }

    @GetMapping("/readTransaction/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Transaction transaction = transactionService.getTransactionDAOImpl().getById(id);
        model.addAttribute("transaction", transaction);
        return "transaction/edit";
    }
    @PostMapping("/readTransaction/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        transactionService.getTransactionDAOImpl().delete(id);
        return "transaction/transaction-list";
    }
}
