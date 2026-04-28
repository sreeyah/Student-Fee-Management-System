package model;

public class Accountant {

    private String name;
    private String password;
    private String email;
    private String contact;

    public Accountant(String name, String password, String email, String contact) {
        this.name = name;
        this.password = utils.PasswordHasher.hashPassword(password);
        this.email = email;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return name + " | " + email + " | " + contact;
    }
}