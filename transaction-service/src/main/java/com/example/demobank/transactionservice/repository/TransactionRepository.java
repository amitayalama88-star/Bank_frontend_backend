package com.example.demobank.transactionservice.repository;

import com.example.demobank.transactionservice.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFromAccountNumberOrToAccountNumberOrderByTimestampDesc(
            String fromAccountNumber, String toAccountNumber);

    List<Transaction> findByFromUsernameOrToUsernameOrderByTimestampDesc(
            String fromUsername, String toUsername);
}
