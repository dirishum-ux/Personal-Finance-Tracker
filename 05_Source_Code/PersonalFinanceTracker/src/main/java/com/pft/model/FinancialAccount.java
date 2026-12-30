package com.pft.model;

import java.math.BigDecimal;

public class FinancialAccount {

    private String accountId;
    private String accountName;
    private AccountType accountType;
    private BigDecimal initialBalance;
    private BigDecimal currentBalance;
    private AccountStatus status;
    private User user;

    public FinancialAccount() {
        this.initialBalance = BigDecimal.ZERO;
        this.currentBalance = BigDecimal.ZERO;
        this.status = AccountStatus.ACTIVE;
    }

    public FinancialAccount(String accountId, String accountName,
                            AccountType accountType, BigDecimal initialBalance) {

        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountId = accountId;
        this.accountName = accountName;
        this.accountType = accountType;
        this.initialBalance = initialBalance;
        this.currentBalance = initialBalance;
        this.status = AccountStatus.ACTIVE;
    }

    // Deposit money
    public void deposit(BigDecimal amount) {

        validateAmount(amount);

        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is inactive.");
        }

        currentBalance = currentBalance.add(amount);
    }

    // Withdraw money
    public void withdraw(BigDecimal amount) {

        validateAmount(amount);

        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is inactive.");
        }

        if (currentBalance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient account balance.");
        }

        currentBalance = currentBalance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    public BigDecimal getBalance() {
        return currentBalance;
    }

    public void activate() {
        status = AccountStatus.ACTIVE;
    }

    public void deactivate() {
        status = AccountStatus.INACTIVE;
    }

    // Getters and setters

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getInitialBalance() {
        return initialBalance;
    }

    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}