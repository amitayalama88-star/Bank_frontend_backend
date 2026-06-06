package com.example.demobank.creditcardservice.service;

import com.example.demobank.creditcardservice.model.CreditCard;
import com.example.demobank.creditcardservice.repository.CreditCardRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CreditCardDataInitializer {

    private final CreditCardRepository repository;

    @PostConstruct
    public void init() {
        for (int i = 2; i <= 27; i++) {
            int customerIndex = i - 2;
            List<CreditCard> cards = repository.findByUserId((long) i);
            CreditCard card = cards.isEmpty() ? new CreditCard() : cards.get(0);
            card.setUserId((long) i);
            card.setCardNumber("41111111" + String.format("%08d", 1000 + i));
            card.setCreditLimit(new BigDecimal(5000 + (customerIndex * 650) + ((customerIndex % 4) * 250)));
            card.setCurrentBalance(new BigDecimal(300 + (customerIndex * 175) + ((customerIndex % 5) * 45)));
            card.setExpiryDate(LocalDate.of(2031, ((customerIndex % 12) + 1), 28));
            card.setCvv(String.format("%03d", 100 + customerIndex));
            card.setActive(true);
            repository.save(card);
        }
    }
}
