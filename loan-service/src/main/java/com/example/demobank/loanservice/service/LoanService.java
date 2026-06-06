package com.example.demobank.loanservice.service;

import com.example.demobank.loanservice.model.Loan;
import com.example.demobank.loanservice.model.LoanStatus;
import com.example.demobank.loanservice.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository repository;

    public Loan applyForLoan(Loan loan) {
        loan.setStatus(LoanStatus.PENDING);
        loan.setStartDate(LocalDate.now());
        return repository.save(loan);
    }

    public List<Loan> getLoansByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    public Loan updateLoanStatus(Long loanId, LoanStatus status) {
        Loan loan = repository.findById(loanId).orElseThrow();
        loan.setStatus(status);
        return repository.save(loan);
    }
}
