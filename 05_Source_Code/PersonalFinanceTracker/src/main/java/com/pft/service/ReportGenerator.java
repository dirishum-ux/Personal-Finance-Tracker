package com.pft.service;

import com.pft.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class ReportGenerator {

    private final TransactionManager transactionManager;
    private final AccountManager accountManager;

    public ReportGenerator() {
        transactionManager = new TransactionManager();
        accountManager = new AccountManager();
    }

    public void generateDailyReport(LocalDate date) {

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expenses = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            if (!transaction.getDate().equals(date)) {
                continue;
            }

            if (transaction instanceof Income) {
                income = income.add(transaction.getAmount());
            }

            if (transaction instanceof Expense) {
                expenses = expenses.add(transaction.getAmount());
            }
        }

        printReport("DAILY REPORT", income, expenses);
    }

    public void generateMonthlyReport(int month, int year) {

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expenses = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            LocalDate date = transaction.getDate();

            if (date.getMonthValue() == month &&
                    date.getYear() == year) {

                if (transaction instanceof Income) {
                    income = income.add(transaction.getAmount());
                }

                if (transaction instanceof Expense) {
                    expenses = expenses.add(transaction.getAmount());
                }
            }
        }

        printReport("MONTHLY REPORT", income, expenses);
    }

    public void generateWeeklyReport(LocalDate startDate) {

        LocalDate endDate = startDate.plusDays(6);

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expenses = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            LocalDate date = transaction.getDate();

            if (!date.isBefore(startDate) &&
                    !date.isAfter(endDate)) {

                if (transaction instanceof Income) {
                    income = income.add(transaction.getAmount());
                }

                if (transaction instanceof Expense) {
                    expenses = expenses.add(transaction.getAmount());
                }
            }
        }

        printReport("WEEKLY REPORT", income, expenses);
    }

    public void generateYearlyReport(int year) {

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expenses = BigDecimal.ZERO;

        for (Transaction transaction :
                transactionManager.getTransactionHistory()) {

            if (transaction.getDate().getYear() == year) {

                if (transaction instanceof Income) {
                    income = income.add(transaction.getAmount());
                }

                if (transaction instanceof Expense) {
                    expenses = expenses.add(transaction.getAmount());
                }
            }
        }

        printReport("YEARLY REPORT", income, expenses);
    }

    private void printReport(
            String title,
            BigDecimal income,
            BigDecimal expenses) {

        System.out.println("\n========== " + title + " ==========");
        System.out.println("Total Income:   " + income);
        System.out.println("Total Expenses: " + expenses);
        System.out.println("Net P/L:        " +
                income.subtract(expenses));
        System.out.println("Total Balance:  " +
                accountManager.calculateTotalBalance());
        System.out.println("====================================\n");
    }
}