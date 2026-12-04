
package com.paytabs.gateway.controller;

import com.paytabs.gateway.ProcessorClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class GatewayController {

    private final ProcessorClient processorClient;

    public GatewayController(ProcessorClient processorClient) {
        this.processorClient = processorClient;
    }

    @PostMapping("/transaction")
    public Object processTransaction(
            @RequestBody Map<String, Object> request) {

        String cardNumber = String.valueOf(request.get("card_number"));
        String type = String.valueOf(request.get("type"));

        double amount;

        try {
            amount = Double.parseDouble(
                    String.valueOf(request.get("amount")));
        } catch (Exception e) {
            return Map.of(
                    "status", "FAILED",
                    "message", "Invalid amount"
            );
        }

        if (cardNumber.equals("null") || !cardNumber.matches("\\d+")) {
            return Map.of("status", "FAILED",
                    "message", "Invalid card number");
        }

        if (amount <= 0) {
            return Map.of("status", "FAILED",
                    "message", "Amount must be greater than zero");
        }

        if (!"withdraw".equals(type) && !"topup".equals(type)) {
            return Map.of("status", "FAILED",
                    "message", "Invalid transaction type");
        }

        if (!cardNumber.startsWith("4")) {
            return Map.of("status", "FAILED",
                    "message", "Card range not supported");
        }

        return processorClient.processTransaction(request);
    }

    @GetMapping("/api/transactions")
    public Object getAllTransactions() {
        return processorClient.getAllTransactions();
    }

    @GetMapping("/api/balance/{cardNumber}")
    public Object getBalance(@PathVariable String cardNumber) {
        return processorClient.getBalance(cardNumber);
    }

    @GetMapping("/api/transactions/{cardNumber}")
    public Object getCustomerTransactions(
            @PathVariable String cardNumber) {
        return processorClient.getCustomerTransactions(cardNumber);
    }
}
