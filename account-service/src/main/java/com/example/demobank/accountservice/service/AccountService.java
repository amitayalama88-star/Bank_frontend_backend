package com.example.demobank.accountservice.service;

import com.example.demobank.accountservice.client.TransactionLogClient;
import com.example.demobank.accountservice.dto.TransactionLogRequest;
import com.example.demobank.accountservice.model.Account;
import com.example.demobank.accountservice.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionLogClient transactionLogClient;

    @Transactional
    public Account createAccount(Account account) {
        if (account.getAccountNumber() == null || account.getAccountNumber().isBlank()) {
            account.setAccountNumber("ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        if (account.getBalance() == null || account.getBalance().compareTo(BigDecimal.ZERO) == 0) {
            account.setBalance(randomOpeningBalance());
        }
        if (account.getType() == null) {
            account.setType(com.example.demobank.accountservice.model.AccountType.SAVINGS);
        }
        account.setActive(true);
        Account saved = accountRepository.save(account);
        logTransaction(TransactionLogRequest.builder()
                .toAccountNumber(saved.getAccountNumber())
                .toUsername(saved.getUsername())
                .amount(saved.getBalance())
                .type("DEPOSIT")
                .description("Account opening deposit")
                .build());
        return saved;
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    public Optional<Account> getAccountByUsername(String username) {
        return accountRepository.findByUsername(username);
    }

    public Optional<Account> getPrimaryAccountByUserId(Long userId) {
        List<Account> accounts = accountRepository.findByUserId(userId);
        return accounts.isEmpty() ? Optional.empty() : Optional.of(accounts.get(0));
    }

    public List<Account> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    public Account updateAccount(Account account) {
        return accountRepository.save(account);
    }

    @Transactional
    public Account addBalance(String accountNumber, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBalance(account.getBalance().add(amount));
        Account saved = accountRepository.save(account);
        logTransaction(TransactionLogRequest.builder()
                .toAccountNumber(saved.getAccountNumber())
                .toUsername(saved.getUsername())
                .amount(amount)
                .type("DEPOSIT")
                .description("Deposit to " + saved.getAccountNumber())
                .build());
        return saved;
    }

    @Transactional
    public Account withdraw(String accountNumber, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        account.setBalance(account.getBalance().subtract(amount));
        Account saved = accountRepository.save(account);
        logTransaction(TransactionLogRequest.builder()
                .fromAccountNumber(saved.getAccountNumber())
                .fromUsername(saved.getUsername())
                .amount(amount)
                .type("WITHDRAWAL")
                .description("Withdrawal from " + saved.getAccountNumber())
                .build());
        return saved;
    }

    @Transactional
    public List<Account> transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account fromAccount = accountRepository.findByAccountNumber(fromAccountNumber)
                .orElseThrow(() -> new RuntimeException("Source account not found"));
        Account toAccount = accountRepository.findByAccountNumber(toAccountNumber)
                .orElseThrow(() -> new RuntimeException("Destination account not found"));
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));
        List<Account> saved = accountRepository.saveAll(List.of(fromAccount, toAccount));
        logTransaction(TransactionLogRequest.builder()
                .fromAccountNumber(fromAccount.getAccountNumber())
                .toAccountNumber(toAccount.getAccountNumber())
                .fromUsername(fromAccount.getUsername())
                .toUsername(toAccount.getUsername())
                .amount(amount)
                .type("TRANSFER")
                .description("Transfer from " + fromAccount.getAccountNumber() + " to " + toAccount.getAccountNumber())
                .build());
        return saved;
    }

    @Transactional
    public boolean transferByName(String fromUser, String toUser, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account source = accountRepository.findByUsername(fromUser)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        Account target = accountRepository.findByUsername(toUser)
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        if (source.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        source.setBalance(source.getBalance().subtract(amount));
        target.setBalance(target.getBalance().add(amount));
        accountRepository.saveAll(List.of(source, target));
        logTransaction(TransactionLogRequest.builder()
                .fromAccountNumber(source.getAccountNumber())
                .toAccountNumber(target.getAccountNumber())
                .fromUsername(source.getUsername())
                .toUsername(target.getUsername())
                .amount(amount)
                .type("TRANSFER")
                .description("Transfer from " + fromUser + " to " + toUser)
                .build());
        return true;
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }
    }

    private BigDecimal randomOpeningBalance() {
        return new BigDecimal(1000 + new Random().nextInt(49000));
    }

    private void logTransaction(TransactionLogRequest request) {
        transactionLogClient.log(request);
    }
}
