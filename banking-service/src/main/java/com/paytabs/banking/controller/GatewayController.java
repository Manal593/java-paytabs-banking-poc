
package com.paytabs.banking.controller;

import com.paytabs.banking.model.Transaction;
import com.paytabs.banking.service.BankingService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class GatewayController {

    private final BankingService bankingService;

    public GatewayController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping("/transaction")
    public Object processTransaction(
            @RequestBody Map<String, Object> request) {

        String cardNumber = String.valueOf(request.get("card_number"));
        String pin = String.valueOf(request.get("pin"));
        String type = String.valueOf(request.get("type"));

        double amount;
        try {
            amount = Double.parseDouble(
                String.valueOf(request.get("amount"))
            );
        } catch (Exception e) {
            return Map.of("status", "FAILED",
                          "message", "Invalid amount");
        }

        if (amount <= 0) {
            return Map.of("status", "FAILED",
                          "message", "Amount must be greater than zero");
        }

        if (!type.equals("withdraw") && !type.equals("topup")) {
            return Map.of("status", "FAILED",
                          "message", "Invalid transaction type");
        }

        if (!cardNumber.startsWith("4")) {
            return Map.of("status", "FAILED",
                          "message", "Card range not supported");
        }

        return bankingService.process(cardNumber, pin, amount, type);
    }
}
