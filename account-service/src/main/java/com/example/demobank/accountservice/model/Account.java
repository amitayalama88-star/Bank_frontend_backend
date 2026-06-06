package com.example.demobank.accountservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String accountNumber;

    private Long userId; // Links to Auth Service User
    private String username; // Added to allow lookup by username

    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private boolean active = true;
}
