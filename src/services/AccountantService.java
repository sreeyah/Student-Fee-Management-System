package services;

import exceptions.BusinessException;
import model.Accountant;
import repository.AccountantRepository;
import utils.Validator;

import java.util.List;

public class AccountantService {

    private AccountantRepository repository;

    public AccountantService(AccountantRepository repository) {
        this.repository = repository;
    }

    // Inside services/AccountantService.java

    public void addAccountant(Accountant accountant) throws BusinessException {
        // 1. Name Validation (Letters only)
        if (!Validator.isValidName(accountant.getName())) {
            throw new BusinessException("Invalid Name! Accountants must use letters only.");
        }

        // 2. Email Validation (Regex)
        if (!Validator.isValidEmail(accountant.getEmail())) {
            throw new BusinessException("Invalid Email format for Accountant.");
        }

        // 3. Contact Validation (10 Digits)
        if (!Validator.isValidContact(accountant.getContact())) {
            throw new BusinessException("Invalid Contact! Must be exactly 10 digits.");
        }

        // 4. Duplicate Check (Crucial for Accountants)
        if (repository.findByName(accountant.getName()) != null) {
            throw new BusinessException("An accountant with this name already exists.");
        }

        repository.save(accountant);
    }

    public List<Accountant> getAllAccountants() {
        return repository.findAll();
    }
}