package com.example.demobank.accountservice.client;

import com.example.demobank.accountservice.dto.TransactionLogRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class TransactionLogClient {

    private static final String TRANSACTION_SERVICE_URL = "http://transaction-service/transactions";

    private final RestTemplate restTemplate;

    public void log(TransactionLogRequest request) {
        restTemplate.postForObject(TRANSACTION_SERVICE_URL, request, Object.class);
    }
}
