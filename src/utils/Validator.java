package utils;

import java.util.regex.Pattern;

public class Validator {
    // Rules defined:
    private static final String NAME_REGEX = "^[a-zA-Z\\s]+$"; // Letters and spaces only
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String CONTACT_REGEX = "^\\d{10}$"; // Exactly 10 digits
    private static final String USERNAME_REGEX = "^[a-zA-Z0-9._-]{4,15}$"; // 4-15 chars, alphanumeric/special

    public static boolean isValidName(String name) {
        return name != null && Pattern.matches(NAME_REGEX, name);
    }

    public static boolean isValidEmail(String email) {
        return email != null && Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean isValidContact(String contact) {
        return contact != null && Pattern.matches(CONTACT_REGEX, contact);
    }

    public static boolean isValidRollNo(int rollNo) {
        // Rule: Integer of 2 digits (10 to 99)
        return rollNo >= 0 && rollNo <= 99;
    }

    public static boolean isValidUsername(String username) {
        return username != null && Pattern.matches(USERNAME_REGEX, username);
    }
}