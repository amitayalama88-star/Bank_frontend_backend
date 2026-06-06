package com.example.demobank.transactionservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(updatable = false)
    private String fromAccountNumber;
    @Column(updatable = false)
    private String toAccountNumber;
    @Column(updatable = false)
    private String fromUsername;
    @Column(updatable = false)
    private String toUsername;
    @Column(updatable = false, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(updatable = false, nullable = false)
    private TransactionType type;

    @Column(updatable = false, nullable = false)
    private LocalDateTime timestamp;
    @Column(updatable = false)
    private String description;

    @PreUpdate
    public void preventUpdate() {
        throw new UnsupportedOperationException("Transaction logs are immutable");
    }

    @PreRemove
    public void preventDelete() {
        throw new UnsupportedOperationException("Transaction logs are immutable");
    }
}
