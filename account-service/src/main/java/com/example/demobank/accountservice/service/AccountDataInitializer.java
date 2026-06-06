package com.example.demobank.accountservice.service;

import com.example.demobank.accountservice.model.Account;
import com.example.demobank.accountservice.model.AccountType;
import com.example.demobank.accountservice.repository.AccountRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountDataInitializer {

    private final AccountRepository accountRepository;

    @PostConstruct
    public void init() {
        Random random = new Random();

        for (char c = 'a'; c <= 'z'; c++) {
            String username = c + "@demobank";
            long userId = c - 'a' + 2;

            var existingByUserId = accountRepository.findByUserId(userId);
            if (!existingByUserId.isEmpty()) {
                Account account = existingByUserId.get(0);
                boolean updated = false;
                if (account.getUsername() == null || account.getUsername().isBlank()) {
                    account.setUsername(username);
                    updated = true;
                }
                if (account.getBalance() == null || account.getBalance().compareTo(BigDecimal.ZERO) == 0) {
                    account.setBalance(new BigDecimal(1000 + random.nextInt(49000)));
                    updated = true;
                }
                if (updated) {
                    accountRepository.save(account);
                }
                continue;
            }

            if (accountRepository.findByUsername(username).isPresent()) {
                continue;
            }

            BigDecimal balance = new BigDecimal(1000 + random.nextInt(49000));

            accountRepository.save(Account.builder()
                    .accountNumber("ACC" + (1000 + userId))
                    .userId(userId)
                    .username(username)
                    .balance(balance)
                    .type(AccountType.SAVINGS)
                    .active(true)
                    .build());
        }
    }
}
