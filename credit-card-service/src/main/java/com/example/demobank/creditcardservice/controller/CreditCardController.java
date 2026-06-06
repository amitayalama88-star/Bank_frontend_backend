package com.example.demobank.creditcardservice.controller;

import com.example.demobank.creditcardservice.model.CreditCard;
import com.example.demobank.creditcardservice.service.CreditCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/credit-cards")
@RequiredArgsConstructor
public class CreditCardController {

    private final CreditCardService service;

    @PostMapping("/issue")
    public CreditCard issueCard(@RequestParam Long userId, @RequestParam BigDecimal limit) {
        return service.issueCard(userId, limit);
    }

    @GetMapping("/user/{userId}")
    public List<CreditCard> getCards(@PathVariable Long userId) {
        return service.getCardsByUserId(userId);
    }

    @PatchMapping("/{id}/status")
    public CreditCard toggleStatus(@PathVariable Long id, @RequestParam boolean active) {
        return service.updateStatus(id, active);
    }
}
