package com.example.demobank.loanservice.service;

import com.example.demobank.loanservice.model.Loan;
import com.example.demobank.loanservice.model.LoanStatus;
import com.example.demobank.loanservice.repository.LoanRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanDataInitializer {

    private final LoanRepository loanRepository;

    @PostConstruct
    public void init() {
        String[] types = {"HOME", "CAR", "PERSONAL", "EDUCATION", "BUSINESS"};

        for (int i = 2; i <= 27; i++) {
            int customerIndex = i - 2;
            List<Loan> userLoans = loanRepository.findByUserId((long) i);
            Loan loan = userLoans.isEmpty() ? new Loan() : userLoans.get(0);
            loan.setUserId((long) i);
            loan.setLoanAmount(new BigDecimal(12000 + (customerIndex * 2300) + ((customerIndex % 6) * 750)));
            loan.setInterestRate(new BigDecimal("5.25").add(new BigDecimal(customerIndex % 7).movePointLeft(2)));
            loan.setDurationMonths(24 + ((customerIndex % 5) * 12));
            loan.setStartDate(LocalDate.of(2026, 1, 1).plusDays(customerIndex * 9L));
            loan.setStatus(LoanStatus.APPROVED);
            loan.setLoanType(types[customerIndex % types.length]);
            loanRepository.save(loan);
        }
    }
}
