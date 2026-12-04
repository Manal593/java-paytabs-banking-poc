package com.paytabs.banking.controller;

import com.paytabs.banking.model.Transaction;
import com.paytabs.banking.service.BankingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ProcessorEndpointController {

    private final BankingService bankingService;

    public ProcessorEndpointController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping("/process")
    public Transaction process(@RequestBody Map<String, Object> request) {

        String cardNumber = String.valueOf(request.get("card_number"));
        String pin = String.valueOf(request.get("pin"));
        double amount = Double.parseDouble(
                String.valueOf(request.get("amount")));
        String type = String.valueOf(request.get("type"));

        return bankingService.process(cardNumber, pin, amount, type);
    }
}
