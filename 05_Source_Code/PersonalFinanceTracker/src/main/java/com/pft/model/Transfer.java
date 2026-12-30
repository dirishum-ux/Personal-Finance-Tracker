package com.pft.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transfer extends Transaction {

    private FinancialAccount sourceAccount;
    private FinancialAccount destinationAccount;

    public Transfer() {
        super();
    }

    public Transfer(String transactionId, BigDecimal amount,
                    LocalDate date, String description,
                    FinancialAccount sourceAccount,
                    FinancialAccount destinationAccount) {

        super(transactionId, amount, date, description);

        if (sourceAccount == null || destinationAccount == null) {
            throw new IllegalArgumentException("Both accounts are required.");
        }

        if (sourceAccount.equals(destinationAccount)) {
            throw new IllegalArgumentException(
                    "Source and destination accounts must be different."
            );
        }

        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
    }

    public FinancialAccount getSourceAccount() {
        return sourceAccount;
    }

    public void setSourceAccount(FinancialAccount sourceAccount) {
        this.sourceAccount = sourceAccount;
    }

    public FinancialAccount getDestinationAccount() {
        return destinationAccount;
    }

    public void setDestinationAccount(FinancialAccount destinationAccount) {
        this.destinationAccount = destinationAccount;
    }
}