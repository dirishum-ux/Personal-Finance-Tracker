package com.pft.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BudgetTest {

    private Budget createBudget() {

        Category category = new Category(
                "CAT001",
                "Food",
                TransactionType.EXPENSE
        );

        return new Budget(
                "BUD001",
                new BigDecimal("5000.00"),
                12,
                2026,
                category,
                null
        );
    }

    @Test
    void shouldCreateBudgetSuccessfully() {

        Budget budget = createBudget();

        assertEquals("BUD001", budget.getBudgetId());

        assertEquals(
                0,
                new BigDecimal("5000.00")
                        .compareTo(budget.getAmount())
        );

        assertEquals(12, budget.getMonth());
        assertEquals(2026, budget.getYear());
    }

    @Test
    void shouldCalculateRemainingBudget() {

        Budget budget = createBudget();

        BigDecimal remaining =
                budget.getRemainingBudget(
                        new BigDecimal("2000.00")
                );

        assertEquals(
                0,
                new BigDecimal("3000.00").compareTo(remaining)
        );
    }

    @Test
    void shouldIdentifyUnderBudgetStatus() {

        Budget budget = createBudget();

        assertEquals(
                BudgetStatus.UNDER_BUDGET,
                budget.getBudgetStatus(
                        new BigDecimal("2000.00")
                )
        );
    }

    @Test
    void shouldIdentifyNearLimitStatus() {

        Budget budget = createBudget();

        assertEquals(
                BudgetStatus.NEAR_LIMIT,
                budget.getBudgetStatus(
                        new BigDecimal("4500.00")
                )
        );
    }

    @Test
    void shouldIdentifyExceededBudgetStatus() {

        Budget budget = createBudget();

        assertEquals(
                BudgetStatus.EXCEEDED,
                budget.getBudgetStatus(
                        new BigDecimal("5500.00")
                )
        );
    }

    @Test
    void shouldRejectNegativeBudgetAmount() {

        Category category = new Category(
                "CAT002",
                "Food",
                TransactionType.EXPENSE
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Budget(
                        "BUD002",
                        new BigDecimal("-100.00"),
                        12,
                        2026,
                        category,
                        null
                )
        );
    }
}