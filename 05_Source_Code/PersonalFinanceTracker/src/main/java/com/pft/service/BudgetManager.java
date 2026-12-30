package com.pft.service;

import com.pft.model.Budget;
import com.pft.repository.BudgetRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class BudgetManager {

    private final BudgetRepository budgetRepository;

    public BudgetManager() {
        budgetRepository = new BudgetRepository();
    }

    public Budget createBudget(
            BigDecimal amount,
            int month,
            int year,
            com.pft.model.Category category,
            com.pft.model.User user) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Budget must be positive.");
        }

        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month.");
        }

        if (year < 2000) {
            throw new IllegalArgumentException("Invalid year.");
        }

        if (category == null ||
                category.getCategoryType() !=
                        com.pft.model.TransactionType.EXPENSE) {
            throw new IllegalArgumentException(
                    "Budget requires an expense category.");
        }

        Budget budget = new Budget(
                UUID.randomUUID().toString(),
                amount,
                month,
                year,
                category,
                user
        );

        budgetRepository.save(budget);

        return budget;
    }

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }

    public Budget getBudget(String budgetId) {
        Budget budget = budgetRepository.findById(budgetId);

        if (budget == null) {
            throw new IllegalArgumentException("Budget not found.");
        }

        return budget;
    }

    public void deleteBudget(String budgetId) {
        getBudget(budgetId);
        budgetRepository.delete(budgetId);
    }

    public void updateBudget(String budgetId, BigDecimal newAmount) {

        if (newAmount == null ||
                newAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Budget amount must be positive.");
        }

        Budget budget = getBudget(budgetId);

        budget.setAmount(newAmount);

        budgetRepository.save(budget);
    }
}