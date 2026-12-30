package com.pft.model;

import java.math.BigDecimal;

public class Budget {

    private String budgetId;
    private BigDecimal amount;
    private int month;
    private int year;

    private Category category;
    private User user;

    public Budget() {
    }

    public Budget(String budgetId, BigDecimal amount,
                  int month, int year, Category category, User user) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Budget amount must be positive.");
        }

        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12.");
        }

        this.budgetId = budgetId;
        this.amount = amount;
        this.month = month;
        this.year = year;
        this.category = category;
        this.user = user;
    }

    public BigDecimal calculateSpentAmount() {
        // Spending will be calculated using Expense transactions.
        return BigDecimal.ZERO;
    }

    public BigDecimal getRemainingBudget(BigDecimal spentAmount) {
        return amount.subtract(spentAmount);
    }

    public BudgetStatus getBudgetStatus(BigDecimal spentAmount) {

        if (spentAmount.compareTo(amount) > 0) {
            return BudgetStatus.EXCEEDED;
        }

        if (spentAmount.compareTo(amount.multiply(
                new BigDecimal("0.90"))) >= 0) {
            return BudgetStatus.NEAR_LIMIT;
        }

        return BudgetStatus.UNDER_BUDGET;
    }

    public String getBudgetId() {
        return budgetId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Budget amount must be positive.");
        }
        this.amount = amount;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public Category getCategory() {
        return category;
    }

    public User getUser() {
        return user;
    }
}