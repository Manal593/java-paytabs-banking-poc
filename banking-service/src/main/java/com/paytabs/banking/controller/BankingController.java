
package com.paytabs.banking.controller;

import com.paytabs.banking.model.Card;
import com.paytabs.banking.model.Transaction;
import com.paytabs.banking.service.BankingService;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BankingController {

    private final BankingService bankingService;

    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping("/process")
    public Transaction process(@RequestBody Map<String, Object> request) {

        String cardNumber = String.valueOf(request.get("card_number"));
        String pin = String.valueOf(request.get("pin"));
        double amount = Double.parseDouble(
            String.valueOf(request.get("amount"))
        );
        String type = String.valueOf(request.get("type"));

        return bankingService.process(cardNumber, pin, amount, type);
    }

   @GetMapping("/balance/{cardNumber}")
public Map<String, Object> getBalance(@PathVariable String cardNumber) {

    if (!cardNumber.startsWith("4")) {
        return Map.of(
            "error", "Card range not supported"
        );
    }

    Card card = bankingService.getCard(cardNumber);

    if (card == null) {
        return Map.of("error", "Invalid card");
    }

    return Map.of(
        "cardHolder", card.getCardHolder(),
        "balance", card.getBalance()
    );
}

    @GetMapping("/transactions")
    public List<Transaction> getTransactions() {
        return bankingService.getTransactions();
    }

    @GetMapping("/transactions/{cardNumber}")
    public List<Transaction> getCustomerTransactions(
            @PathVariable String cardNumber) {
        return bankingService.getCustomerTransactions(cardNumber);
    }
}
