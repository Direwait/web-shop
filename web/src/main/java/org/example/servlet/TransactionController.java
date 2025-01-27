package org.example.servlet;

import org.example.model.Transaction;
import org.example.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.sql.SQLException;
import java.util.List;

@RequestMapping("/transaction")
@Controller
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @RequestMapping("/read")
    public String displayList(Model model) {
        refreshList(model);
        return "transaction/transaction-list";
    }
    private void refreshList(Model model) {
        List<Transaction> list = transactionService.getTransactionDAOImpl().getAll();
        model.addAttribute("listUser", list);
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("transaction") Transaction transaction, BindingResult bindingResult) throws SQLException {
        if(bindingResult.hasFieldErrors()) {
            return "transaction/create";
        }
        transactionService.getTransactionDAOImpl().create(transaction);
        return "redirect:read";
    }

    @GetMapping("/create")
    public String createTransaction(Model model){
        model.addAttribute("transaction", new Transaction());
        return "transaction/create";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("transaction") Transaction transaction, BindingResult bindingResult, @PathVariable("id") int id) {
        if(bindingResult.hasFieldErrors()) {
            return "transaction/edit";
        }
        transactionService.getTransactionDAOImpl().update(transaction,id);
        return "redirect:/transaction/read";
    }

    @GetMapping("/edit/{id}")
    public String editCart(@PathVariable("id") int id, Model model) {
        Transaction transaction = transactionService.getTransactionDAOImpl().getById(id);
        model.addAttribute("transaction", transaction);
        return "transaction/edit";
    }

    @PostMapping("/delete/{id}")
    public String deleteCart(@PathVariable("id") int id) {
        transactionService.getTransactionDAOImpl().delete(id);
        return "redirect:/transaction/read";
    }
}
