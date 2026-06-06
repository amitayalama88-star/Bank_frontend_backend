package com.example.demobank.accountservice.repository;

import com.example.demobank.accountservice.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    Optional<Account> findByUsername(String username);
    List<Account> findByUserId(Long userId);
}
