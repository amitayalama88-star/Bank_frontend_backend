package com.example.demobank.transactionservice.controller;

import com.example.demobank.transactionservice.model.Transaction;
import com.example.demobank.transactionservice.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return service.createTransaction(transaction);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return service.getAllTransactions();
    }

    @GetMapping("/by-account")
    public List<Transaction> getHistoryByAccount(@RequestParam String accountNumber) {
        return service.getTransactionHistory(accountNumber);
    }

    @GetMapping("/by-username")
    public List<Transaction> getHistoryByUsername(@RequestParam String username) {
        return service.getTransactionHistoryByUsername(username);
    }
}
