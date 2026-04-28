import exceptions.BusinessException;
import repository.*;
import services.*;
import model.*;
import utils.PasswordHasher; // Using the utility we discussed
import exceptions.*;

import java.util.Scanner;
import java.io.Console;

public class Main {

    public static void main(String[] args) {

        AccountantRepository accountantRepo = new InMemoryAccountantRepository();
        StudentRepository studentRepo = new InMemoryStudentRepository();

        AuthService authService = new AuthService(accountantRepo);
        AccountantService accountantService = new AccountantService(accountantRepo);
        StudentService studentService = new StudentService(studentRepo);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Fee Management System =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Accountant Login");
            System.out.println("3. Exit");
            System.out.print("Select Option: ");

            int choice = 0;
            try {
                // Ensure we read the full line to keep buffer clean
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (choice == 1) {
                // --- ADMIN SECTION ---
                System.out.print("Username: ");
                String user = sc.nextLine();

                // Using Console for password masking if available
                String pass = getSecurePassword(sc, "Password: ");

                if (authService.adminLogin(user, pass)) {
                    System.out.println("\n>>> Admin Login Successful");

                    boolean adminSession = true;
                    while (adminSession) {
                        System.out.println("\n--- Admin Menu ---");
                        System.out.println("1. Add Accountant");
                        System.out.println("2. View Accountants");
                        System.out.println("3. Logout");
                        System.out.print("Choice: ");

                        int adminChoice;
                        try {
                            adminChoice = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input.");
                            continue;
                        }

                        switch (adminChoice) {
                            case 1:
                                // --- ADMIN SECTION: ADD ACCOUNTANT ---
                                String name = "";
                                while (true) {
                                    System.out.print("Name (Letters only): ");
                                    name = sc.nextLine();
                                    if (utils.Validator.isValidName(name)) break;
                                    System.out.println("Invalid Name! Please use letters only.");
                                }

                                String password = "";
                                while (true) {
                                    System.out.print("Password (Min 8 chars): ");
                                    password = sc.nextLine();
                                    // Check password protocol (Length, complexity etc.)
                                    if (password.length() >= 8) break;
                                    System.out.println("Weak Password! Must be at least 8 characters.");
                                }

                                String email = "";
                                while (true) {
                                    System.out.print("Email: ");
                                    email = sc.nextLine();
                                    if (utils.Validator.isValidEmail(email)) break;
                                    System.out.println("Invalid Email format! Example: user@domain.com");
                                }

                                String contact = "";
                                while (true) {
                                    System.out.print("Contact (10 digits): ");
                                    contact = sc.nextLine();
                                    if (!contact.matches("\\d+")) {
                                        System.out.println("Invalid input! Only numbers are allowed, not letters or symbols.");
                                        continue; // Restart the loop immediately
                                    }

                                    // Stage 2: Check the length
                                    if (contact.length() != 10) {
                                        System.out.println("Invalid length! Contact must be exactly 10 digits.");
                                        continue;
                                    }
                                    break;

                                }

                                try {
                                    // Now create the object and save
                                    Accountant newAcc = new Accountant(name, password, email, contact);
                                    accountantService.addAccountant(newAcc);
                                    System.out.println(">>> Accountant added successfully!");
                                } catch (exceptions.BusinessException e) {
                                    // This handles issues like "Accountant already exists"
                                    System.out.println("Error: " + e.getMessage());
                                }
                                break;
                            case 2:
                                System.out.println("\n--- Registered Accountants ---");
                                accountantService.getAllAccountants().forEach(System.out::println);
                                break;
                            case 3:
                                System.out.println("Logging out from Admin...");
                                adminSession = false;
                                break;
                            default:
                                System.out.println("Invalid Option.");
                        }
                    }
                } else {
                    System.out.println("Invalid admin credentials.");
                }

            } else if (choice == 2) {
                System.out.print("Accountant Name: ");
                String accNameInput = sc.nextLine();

                String accPassInput = getSecurePassword(sc, "Password: ");

                if (authService.accountantLogin(accNameInput, accPassInput)) {
                    System.out.println("\n>>> Accountant Login Successful");

                    boolean accSession = true;
                    while (accSession) {
                        System.out.println("\n--- Accountant Menu ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. View Students");
                        System.out.println("3. Update Student Payment");
                        System.out.println("4. View Students with Due Fees");
                        System.out.println("5. Logout");
                        System.out.print("Choice: ");

                        int accChoice;
                        try {
                            accChoice = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input.");
                            continue;
                        }

                        switch (accChoice) {

                            case 1:
                                // --- ROLL NO (2 Digits) ---
                                int roll = 0;
                                while (true) {
                                    try {
                                        System.out.print("Roll No (1 - 99): ");
                                        roll = Integer.parseInt(sc.nextLine());
                                        if (utils.Validator.isValidRollNo(roll)) break;
                                        System.out.println("Invalid! Roll number must be between 0 and 99.");
                                    } catch (NumberFormatException e) {
                                        System.out.println("Input Error: Please enter a valid integer.");
                                    }
                                }

                                // --- NAME (Letters Only) ---
                                String studentName = "";
                                while (true) {
                                    System.out.print("Name (Letters only): ");
                                    studentName = sc.nextLine();
                                    if (utils.Validator.isValidName(studentName)) break;
                                    System.out.println("Invalid Name! Use letters only (no numbers/special chars).");
                                }

                                // --- EMAIL (Regex) ---
                                String sEmail = "";
                                while (true) {
                                    System.out.print("Email: ");
                                    sEmail = sc.nextLine();
                                    if (utils.Validator.isValidEmail(sEmail)) break;
                                    System.out.println("Invalid Email format! Example: name@domain.com");
                                }

                                // --- COURSE ---
                                System.out.print("Course: ");
                                String course = sc.nextLine(); // Usually no strict regex needed for course names

                                // --- FEE & PAID (Numeric Validation) ---
                                double fee = 0;
                                while (true) {
                                    try {
                                        System.out.print("Total Fee: ");
                                        fee = Double.parseDouble(sc.nextLine());
                                        if (fee >= 0) break;
                                        System.out.println("Fee cannot be negative.");
                                    } catch (NumberFormatException e) {
                                        System.out.println("Input Error: Please enter a valid amount.");
                                    }
                                }

                                double paid = 0;
                                while (true) {
                                    try {
                                        System.out.print("Amount Paid: ");
                                        paid = Double.parseDouble(sc.nextLine());
                                        if (paid >= 0 && paid <= fee) break;
                                        System.out.println("Invalid! Paid amount must be between 0 and " + fee);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Input Error: Please enter a valid amount.");
                                    }
                                }

                                // --- FINAL SUBMISSION ---
                                try {
                                    studentService.addStudent(new model.Student(roll, studentName, sEmail, course, fee, paid));
                                    System.out.println(">>> Student added successfully!");
                                } catch (exceptions.BusinessException e) {
                                    // This catches logic errors, e.g., "Roll No already exists in DB"
                                    System.out.println("System Error: " + e.getMessage());
                                }
                                break;

                            case 2:
                                System.out.println("\n--- All Student Records ---");
                                studentService.getAllStudents().forEach(System.out::println);
                                break;

                            case 3:
                                try {
                                    System.out.print("Enter Student Roll No to update: ");
                                    int updateRoll = Integer.parseInt(sc.nextLine());
                                    System.out.print("Enter Amount Paid: ");
                                    double amount = Double.parseDouble(sc.nextLine());

                                    studentService.updateStudentPayment(updateRoll, amount);
                                    System.out.println("Payment processed successfully!");
                                } catch (BusinessException e) {
                                    // This catches our custom error and prints the specific message
                                    System.err.println(e.getMessage());
                                } catch (NumberFormatException e) {
                                    System.err.println("Error: Please enter valid numbers!");
                                }
                                break;

                            case 4:
                                System.out.println("\n--- Students with Pending Dues ---");
                                studentService.getStudentsWithDueFees().forEach(System.out::println);
                                break;

                            case 5:
                                System.out.println("Logging out from Accountant...");
                                accSession = false;
                                break;

                            default:
                                System.out.println("Invalid Option.");
                        }
                    }
                } else {
                    System.out.println("Invalid accountant credentials.");
                }

            } else if (choice == 3) {
                System.out.println("Exiting system. Goodbye!");
                sc.close();
                System.exit(0);
            } else {
                System.out.println("Invalid selection.");
            }
        }
    }

    private static String getSecurePassword(Scanner sc, String prompt) {
        Console console = System.console();
        if (console != null) {
            char[] passArray = console.readPassword(prompt);
            return new String(passArray);
        } else {
            // Fallback for IDE consoles that don't support masking
            System.out.print(prompt);
            return sc.nextLine();
        }
    }
}