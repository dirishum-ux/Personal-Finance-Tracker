
package com.pft.ui;

import com.pft.model.*;
import com.pft.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);

    private final AccountManager accountManager = new AccountManager();
    private final TransactionManager transactionManager =
            new TransactionManager();
    private final FinanceManager financeManager = new FinanceManager();
    private final BudgetManager budgetManager = new BudgetManager();
    private final ReportGenerator reportGenerator =
            new ReportGenerator();

    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("     PERSONAL FINANCE TRACKER");
            System.out.println("=================================");
            System.out.println("1. Manage Accounts");
            System.out.println("2. Record Income");
            System.out.println("3. Record Expense");
            System.out.println("4. Transfer Money");
            System.out.println("5. View Account Balances");
            System.out.println("6. View Total Balance");
            System.out.println("7. View Transaction History");
            System.out.println("8. Manage Budgets");
            System.out.println("9. Generate Reports");
            System.out.println("0. Exit");

            int choice = readInt("Choose option: ", 0, 9);

            try {
                switch (choice) {

                    case 1 -> manageAccounts();
                    case 2 -> recordIncome();
                    case 3 -> recordExpense();
                    case 4 -> transferMoney();
                    case 5 -> viewAccounts();
                    case 6 -> viewTotalBalance();
                    case 7 -> viewTransactions();
                    case 8 -> manageBudgets();
                    case 9 -> generateReports();

                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using PFT!");
                    }

                    default -> System.out.println("Invalid option.");
                }

            } catch (Exception e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    // ==============================
    // ACCOUNT MANAGEMENT
    // ==============================

    private void manageAccounts() {

        System.out.println("\n1. Create Account");
        System.out.println("2. Update Account");
        System.out.println("3. Deactivate Account");

        int choice = readInt("Choose option: ", 1, 3);

        switch (choice) {

            case 1 -> {

                String name = readRequiredString("Account name: ");

                AccountType type = selectAccountType();

                BigDecimal balance = readAmount("Initial balance: ");

                FinancialAccount account =
                        accountManager.addAccount(name, type, balance);

                System.out.println("Account created.");
                System.out.println("Account ID: " +
                        account.getAccountId());
            }

            case 2 -> {

                viewAccounts();

                String id = readRequiredString("Account ID: ");
                String name = readRequiredString("New account name: ");

                AccountType type = selectAccountType();

                accountManager.updateAccount(id, name, type);

                System.out.println("Account updated.");
            }

            case 3 -> {

                viewAccounts();

                String id = readRequiredString("Account ID: ");

                accountManager.deactivateAccount(id);

                System.out.println("Account deactivated.");
            }

            default -> System.out.println("Invalid option.");
        }
    }

    private AccountType selectAccountType() {

        System.out.println("\nAccount Types:");

        AccountType[] types = AccountType.values();

        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }

        int choice = readInt(
                "Select account type: ", 1, types.length);

        return types[choice - 1];
    }

    // ==============================
    // INCOME
    // ==============================

    private void recordIncome() {

        viewAccounts();

        String accountId = readRequiredString("Account ID: ");

        BigDecimal amount = readAmount("Income amount: ");

        Category category = createCategory(TransactionType.INCOME);

        String description = readRequiredString("Description: ");

        Income income = transactionManager.recordIncome(
                amount,
                LocalDate.now(),
                description,
                accountId,
                category
        );

        System.out.println("Income recorded successfully.");
        System.out.println("Transaction ID: " +
                income.getTransactionId());
    }

    // ==============================
    // EXPENSE
    // ==============================

    private void recordExpense() {

        viewAccounts();

        String accountId = readRequiredString("Account ID: ");

        BigDecimal amount = readAmount("Expense amount: ");

        Category category = createCategory(TransactionType.EXPENSE);

        String description = readRequiredString("Description: ");

        transactionManager.recordExpense(
                amount,
                LocalDate.now(),
                description,
                accountId,
                category
        );

        System.out.println("Expense recorded successfully.");
    }

    // ==============================
    // MONEY TRANSFER
    // ==============================

    private void transferMoney() {

        viewAccounts();

        String source = readRequiredString("Source account ID: ");

        String destination = readRequiredString(
                "Destination account ID: ");

        BigDecimal amount = readAmount("Transfer amount: ");

        String description = readRequiredString("Description: ");

        transactionManager.transferMoney(
                amount,
                LocalDate.now(),
                description,
                source,
                destination
        );

        System.out.println("Transfer completed successfully.");
    }

    // ==============================
    // CATEGORY SELECTION
    // ==============================

    private Category createCategory(TransactionType type) {

        System.out.println("\nAvailable Categories:");

        String[] names;

        if (type == TransactionType.INCOME) {

            names = new String[]{
                    "Salary",
                    "Business",
                    "Investment",
                    "Other"
            };

        } else {

            names = new String[]{
                    "Food",
                    "Transport",
                    "Education",
                    "Housing",
                    "Entertainment",
                    "Other"
            };
        }

        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }

        int choice = readInt(
                "Select category: ", 1, names.length);

        return new Category(
                UUID.randomUUID().toString(),
                names[choice - 1],
                type
        );
    }

    // ==============================
    // VIEW ACCOUNTS
    // ==============================

    private void viewAccounts() {

        List<FinancialAccount> accounts =
                accountManager.getAllAccounts();

        System.out.println("\n========== ACCOUNTS ==========");

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (FinancialAccount account : accounts) {

            System.out.println("-----------------------------");
            System.out.println("Name: " + account.getAccountName());
            System.out.println("ID: " + account.getAccountId());
            System.out.println("Type: " + account.getAccountType());
            System.out.println("Balance: " +
                    account.getCurrentBalance());
            System.out.println("Status: " + account.getStatus());
        }
    }

    // ==============================
    // VIEW TOTAL BALANCE
    // ==============================

    private void viewTotalBalance() {

        System.out.println("Total Balance: " +
                financeManager.getTotalBalance());
    }

    // ==============================
    // VIEW TRANSACTION HISTORY
    // ==============================

    private void viewTransactions() {

        List<Transaction> transactions =
                transactionManager.getTransactionHistory();

        System.out.println(
                "\n========== TRANSACTION HISTORY ==========");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {

            System.out.println("-----------------------------");
            System.out.println("ID: " +
                    transaction.getTransactionId());
            System.out.println("Type: " +
                    transaction.getClass().getSimpleName());
            System.out.println("Amount: " +
                    transaction.getAmount());
            System.out.println("Date: " +
                    transaction.getDate());
            System.out.println("Description: " +
                    transaction.getDescription());
        }
    }

    // ==============================
    // BUDGET MANAGEMENT
    // ==============================

    private void manageBudgets() {

        System.out.println("\n1. Create Budget");
        System.out.println("2. View Budgets");
        System.out.println("3. Update Budget");
        System.out.println("4. Delete Budget");

        int choice = readInt("Choose option: ", 1, 4);

        switch (choice) {

            case 1 -> {

                Category category = createCategory(
                        TransactionType.EXPENSE);

                BigDecimal amount = readAmount("Budget amount: ");

                int month = readInt(
                        "Budget month (1-12): ", 1, 12);

                int year = readInt(
                        "Budget year: ", 1, 9999);

                budgetManager.createBudget(
                        amount,
                        month,
                        year,
                        category,
                        null
                );

                System.out.println("Budget created.");
            }

            case 2 -> {

                List<Budget> budgets =
                        budgetManager.getAllBudgets();

                if (budgets.isEmpty()) {
                    System.out.println("No budgets available.");
                    return;
                }

                for (Budget budget : budgets) {

                    System.out.println("------------------");
                    System.out.println("ID: " +
                            budget.getBudgetId());
                    System.out.println("Amount: " +
                            budget.getAmount());
                    System.out.println("Month: " +
                            budget.getMonth());
                    System.out.println("Year: " +
                            budget.getYear());
                }
            }

            case 3 -> {

                String id = readRequiredString("Budget ID: ");

                BigDecimal amount = readAmount("New amount: ");

                budgetManager.updateBudget(id, amount);

                System.out.println("Budget updated.");
            }

            case 4 -> {

                String id = readRequiredString("Budget ID: ");

                budgetManager.deleteBudget(id);

                System.out.println("Budget deleted.");
            }

            default -> System.out.println("Invalid option.");
        }
    }

    // ==============================
    // REPORT GENERATION
    // ==============================

    private void generateReports() {

        System.out.println("\n1. Daily Report");
        System.out.println("2. Weekly Report");
        System.out.println("3. Monthly Report");
        System.out.println("4. Yearly Report");

        int choice = readInt("Choose report: ", 1, 4);

        switch (choice) {

            case 1 ->
                    reportGenerator.generateDailyReport(
                            LocalDate.now());

            case 2 ->
                    reportGenerator.generateWeeklyReport(
                            LocalDate.now().minusDays(6));

            case 3 -> {

                int month = readInt("Month (1-12): ", 1, 12);
                int year = readInt("Year: ", 1, 9999);

                reportGenerator.generateMonthlyReport(
                        month, year);
            }

            case 4 -> {

                int year = readInt("Year: ", 1, 9999);

                reportGenerator.generateYearlyReport(year);
            }

            default -> System.out.println("Invalid option.");
        }
    }

    // ==============================
    // REUSABLE INPUT VALIDATION
    // ==============================

    /**
     * Reads an integer and keeps asking until valid input is entered.
     */
    private int readInt(String message, int min, int max) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                int value = Integer.parseInt(input);

                if (value < min || value > max) {

                    System.out.println(
                            "Invalid input. Enter a number between "
                                    + min + " and " + max + ".");

                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid datatype. Please enter a whole number.");
            }
        }
    }

    /**
     * Reads a positive monetary amount.
     */
    private BigDecimal readAmount(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                BigDecimal amount = new BigDecimal(input);

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {

                    System.out.println(
                            "Invalid amount. Enter an amount greater than zero.");

                    continue;
                }

                return amount;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid amount format. Please enter a valid number "
                                + "(example: 250.50).");
            }
        }
    }

    /**
     * Reads a required text field.
     */
    private String readRequiredString(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {

                System.out.println(
                        "This field is required. Please enter a value.");

                continue;
            }

            return input;
        }
    }
}
