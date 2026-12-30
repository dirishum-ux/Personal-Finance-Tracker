package com.pft.service;

import com.pft.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class FinanceManager {

    private final AccountManager accountManager;
    private final TransactionManager transactionManager;

    public FinanceManager() {
        accountManager = new AccountManager();
        transactionManager = new TransactionManager();
    }

    public BigDecimal getTotalBalance() {
        return accountManager.calculateTotalBalance();
    }

    public BigDecimal getDailyIncome(LocalDate date) {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            if (transaction instanceof Income &&
                    transaction.getDate().equals(date)) {

                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }

    public BigDecimal getDailyExpenses(LocalDate date) {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            if (transaction instanceof Expense &&
                    transaction.getDate().equals(date)) {

                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }

    public BigDecimal getDailyProfitLoss(LocalDate date) {

        return getDailyIncome(date)
                .subtract(getDailyExpenses(date));
    }

    public BigDecimal getTotalIncome() {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            if (transaction instanceof Income) {
                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }

    public BigDecimal getTotalExpenses() {

        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            if (transaction instanceof Expense) {
                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }

    public List<FinancialAccount> getAccounts() {
        return accountManager.getAllAccounts();
    }

    public List<Transaction> getTransactions() {
        return transactionManager.getTransactionHistory();
    }
}