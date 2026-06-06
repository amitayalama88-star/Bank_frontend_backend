package com.example.demobank.accountservice.controller;

import com.example.demobank.accountservice.model.Account;
import com.example.demobank.accountservice.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        return ResponseEntity.ok(accountService.createAccount(account));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccount(@PathVariable String accountNumber) {
        return accountService.getAccountByNumber(accountNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping("/by-username")
    public ResponseEntity<Account> getAccountByUsername(@RequestParam String username) {
        return accountService.getAccountByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-user-id/{userId}")
    public ResponseEntity<Account> getAccountByUserId(@PathVariable Long userId) {
        return accountService.getPrimaryAccountByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Account> updateAccount(@RequestBody Account account) {
        return ResponseEntity.ok(accountService.updateAccount(account));
    }

    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<Account> addBalance(@PathVariable String accountNumber, @RequestBody BalanceRequest request) {
        return ResponseEntity.ok(accountService.addBalance(accountNumber, request.getAmount()));
    }

    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String accountNumber, @RequestBody BalanceRequest request) {
        return ResponseEntity.ok(accountService.withdraw(accountNumber, request.getAmount()));
    }

    @PostMapping("/transfer")
    public ResponseEntity<List<Account>> transfer(@RequestBody TransferRequest request) {
        return ResponseEntity.ok(accountService.transfer(request.getFromAccountNumber(), request.getToAccountNumber(), request.getAmount()));
    }

    @PostMapping("/transfer-by-name")
    public ResponseEntity<String> transferByName(@RequestBody Map<String, Object> request) {
        String fromUser = (String) request.get("fromUser");
        String toUser = (String) request.get("toUser");
        BigDecimal amount = new BigDecimal(request.get("amount").toString());

        boolean success = accountService.transferByName(fromUser, toUser, amount);
        if (success) return ResponseEntity.ok("Transfer successful");
        return ResponseEntity.badRequest().body("Transfer failed.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }

    public static class BalanceRequest {
        private BigDecimal amount;
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
    }

    public static class TransferRequest {
        private String fromAccountNumber;
        private String toAccountNumber;
        private BigDecimal amount;
        public String getFromAccountNumber() { return fromAccountNumber; }
        public void setFromAccountNumber(String fromAccountNumber) { this.fromAccountNumber = fromAccountNumber; }
        public String getToAccountNumber() { return toAccountNumber; }
        public void setToAccountNumber(String toAccountNumber) { this.toAccountNumber = toAccountNumber; }
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
    }
}
