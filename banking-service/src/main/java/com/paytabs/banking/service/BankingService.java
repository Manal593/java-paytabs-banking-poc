
package com.paytabs.banking.service;

import com.paytabs.banking.model.Card;
import com.paytabs.banking.model.Transaction;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BankingService {

    private final Map<String, Card> cards = new ConcurrentHashMap<>();
    private final List<Transaction> transactions =
        Collections.synchronizedList(new ArrayList<>());

    private final PinService pinService = new PinService();

    @PostConstruct
    public void initialize() {
        String hash = pinService.hashPin("1234");

        cards.put("4111111111111111",
            new Card("4111111111111111",
                "Demo Customer", hash, 10000, "ACTIVE"));

        cards.put("5111111111111111",
            new Card("5111111111111111",
                "Second Customer", hash, 5000, "ACTIVE"));
    }

    public synchronized Transaction process(
            String cardNumber, String pin,
            double amount, String type) {

        String message;
        String status = "FAILED";

        Card card = cards.get(cardNumber);

        if (card == null) {
            message = "Invalid card";
        } else if (!"ACTIVE".equals(card.getStatus())) {
            message = "Card is blocked";
        } else if (!pinService.verifyPin(pin, card.getPinHash())) {
            message = "Invalid PIN";
        } else if (amount <= 0) {
            message = "Amount must be greater than zero";
        } else if (!type.equals("withdraw") && !type.equals("topup")) {
            message = "Invalid transaction type";
        } else if (type.equals("withdraw") && card.getBalance() < amount) {
            message = "Insufficient balance";
        } else {
            if (type.equals("withdraw")) {
                card.setBalance(card.getBalance() - amount);
            } else {
                card.setBalance(card.getBalance() + amount);
            }

            status = "SUCCESS";
            message = "Transaction completed";
        }

        Transaction transaction = new Transaction(
            UUID.randomUUID().toString(),
            cardNumber,
            type,
            amount,
            status,
            message
        );

        transactions.add(transaction);
        return transaction;
    }

    public Card getCard(String cardNumber) {
        return cards.get(cardNumber);
    }

    public List<Transaction> getTransactions() {
        synchronized (transactions) {
            return new ArrayList<>(transactions);
        }
    }

    public List<Transaction> getCustomerTransactions(String cardNumber) {
        synchronized (transactions) {
            return transactions.stream()
                .filter(t -> t.getCardNumber().equals(cardNumber))
                .toList();
        }
    }
}
