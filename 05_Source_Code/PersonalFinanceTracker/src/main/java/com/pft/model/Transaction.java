package com.pft.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Transaction {

    private String transactionId;
    private BigDecimal amount;
    private LocalDate date;
    private String description;

    public Transaction() {
        this.date = LocalDate.now();
    }

    public Transaction(String transactionId, BigDecimal amount,
                       LocalDate date, String description) {

        setAmount(amount);

        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID is required.");
        }

        this.transactionId = transactionId;
        this.date = date == null ? LocalDate.now() : date;
        this.description = description;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero.");
        }

        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException(
                    "Transaction date is required.");
        }

        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}