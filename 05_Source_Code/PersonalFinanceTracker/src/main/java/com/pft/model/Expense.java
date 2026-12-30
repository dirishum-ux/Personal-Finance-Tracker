package com.pft.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense extends Transaction {

    private FinancialAccount account;
    private Category category;

    public Expense() {
        super();
    }

    public Expense(String transactionId, BigDecimal amount,
                   LocalDate date, String description,
                   FinancialAccount account, Category category) {

        super(transactionId, amount, date, description);

        this.account = account;
        this.category = category;
    }

    public FinancialAccount getAccount() {
        return account;
    }

    public void setAccount(FinancialAccount account) {
        this.account = account;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}