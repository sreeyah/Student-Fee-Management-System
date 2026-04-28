package repository;

import model.Accountant;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAccountantRepository implements AccountantRepository {

    private List<Accountant> accountants = new ArrayList<>();

    @Override
    public void save(Accountant accountant) {
        accountants.add(accountant);
    }

    @Override
    public List<Accountant> findAll() {
        return accountants;
    }

    @Override
    public Accountant findByName(String name) {

        for (Accountant a : accountants) {
            if (a.getName().equals(name)) {
                return a;
            }
        }

        return null;
    }
}