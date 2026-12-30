package com.pft.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FinancialAccountTest {

    @Test
    void shouldCreateAccountSuccessfully() {

        FinancialAccount account = new FinancialAccount(
                "ACC001",
                "CBE",
                AccountType.BANK,
                new BigDecimal("1000.00")
        );

        assertEquals("ACC001", account.getAccountId());
        assertEquals("CBE", account.getAccountName());

        assertEquals(
                0,
                new BigDecimal("1000.00")
                        .compareTo(account.getCurrentBalance())
        );
    }

    @Test
    void shouldDepositMoneySuccessfully() {

        FinancialAccount account = new FinancialAccount(
                "ACC002",
                "Cash",
                AccountType.CASH,
                new BigDecimal("500.00")
        );

        account.deposit(new BigDecimal("200.00"));

        assertEquals(
                0,
                new BigDecimal("700.00")
                        .compareTo(account.getCurrentBalance())
        );
    }

    @Test
    void shouldWithdrawMoneySuccessfully() {

        FinancialAccount account = new FinancialAccount(
                "ACC003",
                "Telebirr",
                AccountType.WALLET,
                new BigDecimal("1000.00")
        );

        account.withdraw(new BigDecimal("300.00"));

        assertEquals(
                0,
                new BigDecimal("700.00")
                        .compareTo(account.getCurrentBalance())
        );
    }

    @Test
    void shouldRejectWithdrawalWhenBalanceIsInsufficient() {

        FinancialAccount account = new FinancialAccount(
                "ACC004",
                "Awash Bank",
                AccountType.BANK,
                new BigDecimal("500.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> account.withdraw(new BigDecimal("600.00"))
        );

        assertEquals(
                0,
                new BigDecimal("500.00")
                        .compareTo(account.getCurrentBalance())
        );
    }

    @Test
    void shouldRejectNegativeInitialBalance() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new FinancialAccount(
                        "ACC005",
                        "CBE",
                        AccountType.BANK,
                        new BigDecimal("-100.00")
                )
        );
    }
}