package com.pft.service;

import com.pft.model.*;
import com.pft.repository.AccountRepository;
import com.pft.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class TransactionManager {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionManager() {
        accountRepository = new AccountRepository();
        transactionRepository = new TransactionRepository();
    }

    // RECORD INCOME

    public Income recordIncome(
            BigDecimal amount,
            LocalDate date,
            String description,
            String accountId,
            Category category) {

        validateTransaction(amount, date);

        validateCategory(category, TransactionType.INCOME);

        FinancialAccount account = getActiveAccount(accountId);

        Income income = new Income(
                UUID.randomUUID().toString(),
                amount,
                date,
                description,
                account,
                category
        );

        account.deposit(amount);

        accountRepository.save(account);

        try {
            transactionRepository.save(income);
        } catch (RuntimeException e) {
            account.withdraw(amount);
            accountRepository.save(account);
            throw e;
        }

        return income;
    }

    // RECORD EXPENSE

    public Expense recordExpense(
            BigDecimal amount,
            LocalDate date,
            String description,
            String accountId,
            Category category) {

        validateTransaction(amount, date);

        validateCategory(category, TransactionType.EXPENSE);

        FinancialAccount account = getActiveAccount(accountId);

        account.withdraw(amount);

        Expense expense = new Expense(
                UUID.randomUUID().toString(),
                amount,
                date,
                description,
                account,
                category
        );

        accountRepository.save(account);

        try {
            transactionRepository.save(expense);
        } catch (RuntimeException e) {
            account.deposit(amount);
            accountRepository.save(account);
            throw e;
        }

        return expense;
    }

    // TRANSFER MONEY

    public Transfer transferMoney(
            BigDecimal amount,
            LocalDate date,
            String description,
            String sourceAccountId,
            String destinationAccountId) {

        validateTransaction(amount, date);

        if (sourceAccountId == null ||
                destinationAccountId == null ||
                sourceAccountId.equals(destinationAccountId)) {

            throw new IllegalArgumentException(
                    "Select two different accounts.");
        }

        FinancialAccount source =
                getActiveAccount(sourceAccountId);

        FinancialAccount destination =
                getActiveAccount(destinationAccountId);

        source.withdraw(amount);
        destination.deposit(amount);

        Transfer transfer = new Transfer(
                UUID.randomUUID().toString(),
                amount,
                date,
                description,
                source,
                destination
        );

        accountRepository.saveAll(
                getUpdatedAccounts(source, destination));

        try {
            transactionRepository.save(transfer);
        } catch (RuntimeException e) {
            source.deposit(amount);
            destination.withdraw(amount);

            accountRepository.saveAll(
                    getUpdatedAccounts(source, destination));

            throw e;
        }

        return transfer;
    }

    // UPDATE TRANSACTION

    public void updateTransaction(
            String transactionId,
            BigDecimal newAmount,
            LocalDate newDate,
            String newDescription) {

        validateTransaction(newAmount, newDate);

        Transaction transaction =
                transactionRepository.findById(transactionId);

        if (transaction == null) {
            throw new IllegalArgumentException(
                    "Transaction not found.");
        }

        BigDecimal oldAmount = transaction.getAmount();

        BigDecimal difference = newAmount.subtract(oldAmount);

        if (transaction instanceof Income income) {

            FinancialAccount account = getActiveAccount(
                    income.getAccount().getAccountId());

            if (difference.compareTo(BigDecimal.ZERO) > 0) {
                account.deposit(difference);
            } else if (difference.compareTo(BigDecimal.ZERO) < 0) {
                account.withdraw(difference.abs());
            }

            income.setAmount(newAmount);
            income.setDate(newDate);
            income.setDescription(newDescription);

            accountRepository.save(account);
            transactionRepository.save(income);

        } else if (transaction instanceof Expense expense) {

            FinancialAccount account = getActiveAccount(
                    expense.getAccount().getAccountId());

            if (difference.compareTo(BigDecimal.ZERO) > 0) {
                account.withdraw(difference);
            } else if (difference.compareTo(BigDecimal.ZERO) < 0) {
                account.deposit(difference.abs());
            }

            expense.setAmount(newAmount);
            expense.setDate(newDate);
            expense.setDescription(newDescription);

            accountRepository.save(account);
            transactionRepository.save(expense);

        } else if (transaction instanceof Transfer transfer) {

            FinancialAccount source = getActiveAccount(
                    transfer.getSourceAccount().getAccountId());

            FinancialAccount destination = getActiveAccount(
                    transfer.getDestinationAccount().getAccountId());

            if (difference.compareTo(BigDecimal.ZERO) > 0) {
                source.withdraw(difference);
                destination.deposit(difference);
            } else if (difference.compareTo(BigDecimal.ZERO) < 0) {
                source.deposit(difference.abs());
                destination.withdraw(difference.abs());
            }

            transfer.setAmount(newAmount);
            transfer.setDate(newDate);
            transfer.setDescription(newDescription);

            accountRepository.saveAll(
                    getUpdatedAccounts(source, destination));

            transactionRepository.save(transfer);
        }
    }

    // DELETE TRANSACTION

    public void deleteTransaction(String transactionId) {

        Transaction transaction =
                transactionRepository.findById(transactionId);

        if (transaction == null) {
            throw new IllegalArgumentException(
                    "Transaction not found.");
        }

        if (transaction instanceof Income income) {

            FinancialAccount account = getActiveAccount(
                    income.getAccount().getAccountId());

            account.withdraw(income.getAmount());

            accountRepository.save(account);

        } else if (transaction instanceof Expense expense) {

            FinancialAccount account = getActiveAccount(
                    expense.getAccount().getAccountId());

            account.deposit(expense.getAmount());

            accountRepository.save(account);

        } else if (transaction instanceof Transfer transfer) {

            FinancialAccount source = getActiveAccount(
                    transfer.getSourceAccount().getAccountId());

            FinancialAccount destination = getActiveAccount(
                    transfer.getDestinationAccount().getAccountId());

            source.deposit(transfer.getAmount());
            destination.withdraw(transfer.getAmount());

            accountRepository.saveAll(
                    getUpdatedAccounts(source, destination));
        }

        transactionRepository.delete(transactionId);
    }

    // VALIDATE TRANSACTION

    public void validateTransaction(
            BigDecimal amount,
            LocalDate date) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Amount must be greater than zero.");
        }

        if (date == null) {
            throw new IllegalArgumentException(
                    "Transaction date is required.");
        }

        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Future transaction dates are not allowed.");
        }
    }

    // TRANSACTION HISTORY

    public List<Transaction> getTransactionHistory() {

        List<Transaction> transactions =
                transactionRepository.findAll();

        transactions.sort(
                (a, b) -> b.getDate().compareTo(a.getDate()));

        return transactions;
    }

    // HELPER METHODS

    private FinancialAccount getActiveAccount(String accountId) {

        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException(
                    "Account ID is required.");
        }

        FinancialAccount account =
                accountRepository.findById(accountId);

        if (account == null) {
            throw new IllegalArgumentException(
                    "Account not found.");
        }

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Account is inactive.");
        }

        return account;
    }

    private void validateCategory(
            Category category,
            TransactionType expectedType) {

        if (category == null ||
                category.getCategoryType() != expectedType) {

            throw new IllegalArgumentException(
                    "Invalid transaction category.");
        }
    }

    private List<FinancialAccount> getUpdatedAccounts(
            FinancialAccount first,
            FinancialAccount second) {

        List<FinancialAccount> accounts =
                accountRepository.findAll();

        accounts.removeIf(account ->
                account.getAccountId().equals(first.getAccountId()) ||
                        account.getAccountId().equals(second.getAccountId()));

        accounts.add(first);
        accounts.add(second);

        return accounts;
    }
}