package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Transaction extends Expense {

    private String  transactionId;

    private BigDecimal amount;

    private LocalDate  date;

    private String  description;

    public User 1;

    /**
     * Default constructor
     */
    public Transaction() {
    }

    public abstract void getTransactionType();

    public void getAmount() {
        // TODO implement here
    }

    public void getDate() {
        // TODO implement here
    }
}
