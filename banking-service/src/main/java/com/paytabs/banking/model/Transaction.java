
package com.paytabs.banking.model;

import java.time.LocalDateTime;

public class Transaction {

    private String transactionId;
    private String cardNumber;
    private String type;
    private double amount;
    private String status;
    private String message;
    private LocalDateTime timestamp;

    public Transaction(String transactionId, String cardNumber,
                       String type, double amount,
                       String status, String message) {
        this.transactionId = transactionId;
        this.cardNumber = cardNumber;
        this.type = type;
        this.amount = amount;
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
