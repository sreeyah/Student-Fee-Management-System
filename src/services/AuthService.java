package services;

import model.Accountant;
import repository.AccountantRepository;
import utils.PasswordHasher;

public class AuthService {

    private AccountantRepository accountantRepository;

    public AuthService(AccountantRepository accountantRepository) {
        this.accountantRepository = accountantRepository;
    }

    public boolean adminLogin(String username, String password) {
        return username.equals("admin") && password.equals("admin123");
    }

    public boolean accountantLogin(String name, String password) {

        Accountant accountant = accountantRepository.findByName(name);

        if (accountant == null) {
            return false;
        }
        String hashedInput = PasswordHasher.hashPassword(password);
        return hashedInput.equals(accountant.getPassword());
    }
}