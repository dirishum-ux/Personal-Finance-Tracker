package com.pft.repository;

import com.pft.model.*;

import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    private static final String FILE = "data/transactions.json";

    private static class TransactionData {

        List<Income> incomes = new ArrayList<>();
        List<Expense> expenses = new ArrayList<>();
        List<Transfer> transfers = new ArrayList<>();
    }

    private TransactionData load() {

        return JsonStorage.read(
                FILE,
                TransactionData.class,
                new TransactionData()
        );
    }

    private void saveData(TransactionData data) {
        JsonStorage.write(FILE, data);
    }

    public void save(Income income) {

        TransactionData data = load();

        data.incomes.removeIf(t ->
                t.getTransactionId().equals(
                        income.getTransactionId()));

        data.incomes.add(income);

        saveData(data);
    }

    public void save(Expense expense) {

        TransactionData data = load();

        data.expenses.removeIf(t ->
                t.getTransactionId().equals(
                        expense.getTransactionId()));

        data.expenses.add(expense);

        saveData(data);
    }

    public void save(Transfer transfer) {

        TransactionData data = load();

        data.transfers.removeIf(t ->
                t.getTransactionId().equals(
                        transfer.getTransactionId()));

        data.transfers.add(transfer);

        saveData(data);
    }

    public List<Income> findAllIncomes() {
        return load().incomes;
    }

    public List<Expense> findAllExpenses() {
        return load().expenses;
    }

    public List<Transfer> findAllTransfers() {
        return load().transfers;
    }

    public void delete(String id) {

        TransactionData data = load();

        data.incomes.removeIf(t ->
                t.getTransactionId().equals(id));

        data.expenses.removeIf(t ->
                t.getTransactionId().equals(id));

        data.transfers.removeIf(t ->
                t.getTransactionId().equals(id));

        saveData(data);
    }

    public List<Transaction> findAll() {

        TransactionData data = load();

        List<Transaction> transactions = new ArrayList<>();

        transactions.addAll(data.incomes);
        transactions.addAll(data.expenses);
        transactions.addAll(data.transfers);

        return transactions;
    }

    public Transaction findById(String id) {

        return findAll().stream()
                .filter(t -> t.getTransactionId().equals(id))
                .findFirst()
                .orElse(null);
    }
}