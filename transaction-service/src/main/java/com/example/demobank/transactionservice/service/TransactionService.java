package com.example.demobank.transactionservice.service;

import com.example.demobank.transactionservice.model.Transaction;
import com.example.demobank.transactionservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repository;

    public Transaction createTransaction(Transaction transaction) {
        if (transaction.getAmount() == null || transaction.getAmount().signum() <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }
        if (transaction.getType() == null) {
            throw new RuntimeException("Transaction type is required");
        }
        transaction.setId(null);
        transaction.setTimestamp(LocalDateTime.now());
        return repository.save(transaction);
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        return repository.findByFromAccountNumberOrToAccountNumberOrderByTimestampDesc(
                accountNumber, accountNumber);
    }

    public List<Transaction> getTransactionHistoryByUsername(String username) {
        return repository.findByFromUsernameOrToUsernameOrderByTimestampDesc(username, username);
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAll().stream()
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .toList();
    }
}
