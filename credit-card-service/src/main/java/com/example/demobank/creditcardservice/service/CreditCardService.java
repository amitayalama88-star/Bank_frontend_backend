package com.example.demobank.creditcardservice.service;

import com.example.demobank.creditcardservice.model.CreditCard;
import com.example.demobank.creditcardservice.repository.CreditCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CreditCardService {

    private final CreditCardRepository repository;

    public CreditCard issueCard(Long userId, BigDecimal limit) {
        CreditCard card = CreditCard.builder()
                .userId(userId)
                .cardNumber(generateCardNumber())
                .creditLimit(limit)
                .currentBalance(BigDecimal.ZERO)
                .expiryDate(LocalDate.now().plusYears(5))
                .cvv(String.format("%03d", new Random().nextInt(1000)))
                .active(true)
                .build();
        return repository.save(card);
    }

    private String generateCardNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public List<CreditCard> getCardsByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    public CreditCard updateStatus(Long cardId, boolean active) {
        CreditCard card = repository.findById(cardId).orElseThrow();
        card.setActive(active);
        return repository.save(card);
    }
}
