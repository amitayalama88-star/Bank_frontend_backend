package com.example.demobank.loanservice.controller;

import com.example.demobank.loanservice.model.Loan;
import com.example.demobank.loanservice.model.LoanStatus;
import com.example.demobank.loanservice.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService service;

    @PostMapping("/apply")
    public Loan apply(@RequestBody Loan loan) {
        return service.applyForLoan(loan);
    }

    @GetMapping("/user/{userId}")
    public List<Loan> getLoans(@PathVariable Long userId) {
        return service.getLoansByUserId(userId);
    }

    @PatchMapping("/{id}/status")
    public Loan updateStatus(@PathVariable Long id, @RequestParam LoanStatus status) {
        return service.updateLoanStatus(id, status);
    }
}
