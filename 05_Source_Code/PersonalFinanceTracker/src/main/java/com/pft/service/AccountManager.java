package com.pft.service;

import com.pft.model.FinancialAccount;
import com.pft.model.AccountType;
import com.pft.model.AccountStatus;
import com.pft.repository.AccountRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class AccountManager {

    private final AccountRepository accountRepository;

    /**
     * Default constructor
     */
    public AccountManager() {
        this.accountRepository = new AccountRepository();
    }

    /**
     * Create a new financial account.
     */
    public FinancialAccount addAccount(
            String accountName,
            AccountType accountType,
            BigDecimal initialBalance) {

        if (accountName == null || accountName.isBlank()) {
            throw new IllegalArgumentException(
                    "Account name cannot be empty.");
        }

        if (accountType == null) {
            throw new IllegalArgumentException(
                    "Account type is required.");
        }

        if (initialBalance == null ||
                initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative.");
        }

        String accountId = UUID.randomUUID().toString();

        FinancialAccount account = new FinancialAccount(
                accountId,
                accountName,
                accountType,
                initialBalance
        );

        accountRepository.save(account);

        return account;
    }

    /**
     * Update account information.
     */
    public FinancialAccount updateAccount(
            String accountId,
            String newAccountName,
            AccountType newAccountType) {

        FinancialAccount account = getAccount(accountId);

        if (newAccountName == null || newAccountName.isBlank()) {
            throw new IllegalArgumentException(
                    "Account name cannot be empty.");
        }

        if (newAccountType == null) {
            throw new IllegalArgumentException(
                    "Account type is required.");
        }

        account.setAccountName(newAccountName);
        account.setAccountType(newAccountType);

        accountRepository.save(account);

        return account;
    }

    /**
     * Deactivate a financial account.
     */
    public void deactivateAccount(String accountId) {

        FinancialAccount account = getAccount(accountId);

        if (account.getStatus() == AccountStatus.INACTIVE) {
            throw new IllegalStateException(
                    "Account is already inactive.");
        }

        account.deactivate();

        accountRepository.save(account);
    }

    /**
     * Calculate the total balance across all accounts.
     */
    public BigDecimal calculateTotalBalance() {

        List<FinancialAccount> accounts =
                accountRepository.findAll();

        BigDecimal totalBalance = BigDecimal.ZERO;

        for (FinancialAccount account : accounts) {
            totalBalance = totalBalance.add(
                    account.getCurrentBalance()
            );
        }

        return totalBalance;
    }

    /**
     * Retrieve an account using its ID.
     */
    public FinancialAccount getAccount(String accountId) {

        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException(
                    "Account ID cannot be empty.");
        }

        FinancialAccount account =
                accountRepository.findById(accountId);

        if (account == null) {
            throw new IllegalArgumentException(
                    "Account not found: " + accountId);
        }

        return account;
    }

    /**
     * Retrieve all financial accounts.
     */
    public List<FinancialAccount> getAllAccounts() {

        return accountRepository.findAll();
    }

    /**
     * Retrieve the current balance of an account.
     */
    public BigDecimal getAccountBalance(String accountId) {

        FinancialAccount account = getAccount(accountId);

        return account.getCurrentBalance();
    }
}