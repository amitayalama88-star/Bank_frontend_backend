package com.example.demobank.creditcardservice.repository;

import com.example.demobank.creditcardservice.model.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {
    Optional<CreditCard> findByCardNumber(String cardNumber);
    List<CreditCard> findByUserId(Long userId);
}
