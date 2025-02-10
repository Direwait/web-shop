package org.example.servlet;

import jakarta.validation.Valid;
import org.example.DAO.dto.TransactionDTO;
import org.example.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/transactions")
@RestController
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @GetMapping
    public List<TransactionDTO> getAll() {
        return transactionService.getAll();
    }

    @GetMapping("/{id}")
    public TransactionDTO getById(@PathVariable Integer id) {
        return transactionService.getById(id);
    }

    @PostMapping
    public TransactionDTO createTransaction(@Valid @RequestBody TransactionDTO transactionDTO) {
        return transactionService.createDto(transactionDTO);
    }

    @PutMapping("/{id}")
    public TransactionDTO updateTransaction(@PathVariable Integer id, @Valid @RequestBody TransactionDTO cartDTO) {
        return transactionService.updateDto(id, cartDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Integer id) {
        transactionService.deleteById(id);
    }
}
