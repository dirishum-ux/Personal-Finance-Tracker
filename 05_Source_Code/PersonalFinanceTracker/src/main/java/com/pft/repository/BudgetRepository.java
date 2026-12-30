package com.pft.repository;

import com.pft.model.Budget;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class BudgetRepository {

    private static final String FILE = "data/budgets.json";

    public List<Budget> findAll() {

        return JsonStorage.read(
                FILE,
                new TypeToken<List<Budget>>() {}.getType(),
                new ArrayList<>()
        );
    }

    public Budget findById(String id) {

        return findAll().stream()
                .filter(b -> b.getBudgetId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void save(Budget budget) {

        List<Budget> budgets = findAll();

        budgets.removeIf(b -> b.getBudgetId().equals(budget.getBudgetId()));

        budgets.add(budget);

        JsonStorage.write(FILE, budgets);
    }

    public void saveAll(List<Budget> budgets) {
        JsonStorage.write(FILE, budgets);
    }

    public void delete(String id) {

        List<Budget> budgets = findAll();

        budgets.removeIf(b -> b.getBudgetId().equals(id));

        JsonStorage.write(FILE, budgets);
    }
}