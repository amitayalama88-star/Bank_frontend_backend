package com.example.demobank.loanservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private BigDecimal loanAmount;
    private BigDecimal interestRate;
    private Integer durationMonths;
    private LocalDate startDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private String loanType; // e.g., HOME, CAR, PERSONAL
}
