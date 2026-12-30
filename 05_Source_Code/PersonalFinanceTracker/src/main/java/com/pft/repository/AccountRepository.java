package com.pft.repository;

import com.pft.model.FinancialAccount;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class AccountRepository {

    private static final String FILE = "data/accounts.json";

    public List<FinancialAccount> findAll() {

        return JsonStorage.read(
                FILE,
                new TypeToken<List<FinancialAccount>>() {}.getType(),
                new ArrayList<>()
        );
    }

    public FinancialAccount findById(String id) {

        return findAll().stream()
                .filter(a -> a.getAccountId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void save(FinancialAccount account) {

        List<FinancialAccount> accounts = findAll();

        accounts.removeIf(a ->
                a.getAccountId().equals(account.getAccountId()));

        accounts.add(account);

        JsonStorage.write(FILE, accounts);
    }

    public void saveAll(List<FinancialAccount> accounts) {
        JsonStorage.write(FILE, accounts);
    }

    public void delete(String id) {

        List<FinancialAccount> accounts = findAll();

        accounts.removeIf(a -> a.getAccountId().equals(id));

        JsonStorage.write(FILE, accounts);
    }
}