package com.budgetops.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.budgetops.backend.entity.Transaction;
import com.budgetops.backend.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(final TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public Transaction createTransaction(@RequestBody final Transaction transaction) {
        return transactionService.createTransaction(transaction);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable final Long id) {
        return transactionService.getTransactionById(id);
    }
    
    @GetMapping("/summary/total-income")
    public Double getTotalIncome() {
    	return transactionService.getTotalIncome();
    }
    
    @GetMapping("/summary/total-expenses")
    public Double getTotalExpenses() {
    	return transactionService.getTotalExpenses();
    }

    @PutMapping("/{id}")
    public Transaction updateTransaction(@PathVariable final Long id,
            @RequestBody final Transaction transaction) {
        return transactionService.updateTransaction(id, transaction);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable final Long id) {
        transactionService.deleteTransaction(id);
    }

}