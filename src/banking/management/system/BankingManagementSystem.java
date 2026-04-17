/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banking.management.system;

import exception.BankException;
import model.User;
import model.Admin;
import model.Staff;
import model.Customer;
import model.Account;
import service.BankService;

import java.util.Scanner;

/**
 *
 * @author Abir Karmokar
 */
public class BankingManagementSystem {
private static final Scanner sc = new Scanner(System.in);
    private static final BankService bankService = new BankService();

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     WELCOME TO THE BANKING SYSTEM");
        System.out.println("==========================================");

        while (true) {
            System.out.println("\n[1] Login");
            System.out.println("[0] Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            } else if (choice.equals("1")) {
                handleLogin();
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // =========================================================================
    //  LOGIN
    // =========================================================================

    private static void handleLogin() {
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        User user = bankService.login(username, password);

        if (user == null) {
            System.out.println("Invalid credentials. Please try again.");
            return;
        }

        System.out.println("\nLogin successful! Welcome, " + user.getName() + " [" + user.getRole() + "]");

        switch (user.getRole()) {
            case "Admin":    adminMenu((Admin) user);    break;
            case "Staff":    staffMenu((Staff) user);    break;
            case "Customer": customerMenu((Customer) user); break;
            default: System.out.println("Unknown role.");
        }
    }

    // =========================================================================
    //  ADMIN MENU
    // =========================================================================

    private static void adminMenu(Admin admin) {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("[1]  Create Account");
            System.out.println("[2]  Delete Account");
            System.out.println("[3]  View All Accounts");
            System.out.println("[4]  Search Account");
            System.out.println("[5]  Update Account Info");
            System.out.println("[6]  Generate Report");
            System.out.println("[7]  Add Staff");
            System.out.println("[8]  View All Staff");
            System.out.println("[0]  Logout");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": createAccountFlow(); break;
                    case "2": deleteAccountFlow(); break;
                    case "3": bankService.viewAllAccounts(); break;
                    case "4": searchAccountFlow(); break;
                    case "5": updateAccountFlow(); break;
                    case "6": bankService.generateReport(); break;
                    case "7": addStaffFlow(); break;
                    case "8": bankService.viewAllStaff(); break;
                    case "0": System.out.println("Logged out."); return;
                    default: System.out.println("Invalid option.");
                }
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // =========================================================================
    //  STAFF MENU
    // =========================================================================

    private static void staffMenu(Staff staff) {
        while (true) {
            System.out.println("\n===== STAFF MENU =====");
            System.out.println("[1]  Create Account");
            System.out.println("[2]  View All Accounts");
            System.out.println("[3]  Search Account");
            System.out.println("[4]  Deposit Money");
            System.out.println("[5]  Withdraw Money");
            System.out.println("[6]  Transfer Money");
            System.out.println("[7]  Update Account Info");
            System.out.println("[0]  Logout");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": createAccountFlow(); break;
                    case "2": bankService.viewAllAccounts(); break;
                    case "3": searchAccountFlow(); break;
                    case "4": depositFlow(); break;
                    case "5": withdrawFlow(); break;
                    case "6": transferFlow(); break;
                    case "7": updateAccountFlow(); break;
                    case "0": System.out.println("Logged out."); return;
                    default: System.out.println("Invalid option.");
                }
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // =========================================================================
    //  CUSTOMER MENU
    // =========================================================================

    private static void customerMenu(Customer customer) {
        while (true) {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("[1]  Search My Account");
            System.out.println("[2]  View Balance");
            System.out.println("[3]  Deposit Money");
            System.out.println("[4]  Withdraw Money");
            System.out.println("[5]  Transfer Money");
            System.out.println("[6]  Update My Info");
            System.out.println("[0]  Logout");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        Account acc = bankService.searchAccount(customer.getAccountNumber());
                        System.out.println(acc);
                        break;
                    case "2":
                        double bal = bankService.viewBalance(customer.getAccountNumber());
                        System.out.printf("Your balance: %.2f%n", bal);
                        break;
                    case "3": depositFlow(customer.getAccountNumber()); break;
                    case "4": withdrawFlow(customer.getAccountNumber()); break;
                    case "5": transferFlow(customer.getAccountNumber()); break;
                    case "6": updateCustomerInfoFlow(customer.getCustomerId()); break;
                    case "0": System.out.println("Logged out."); return;
                    default: System.out.println("Invalid option.");
                }
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // =========================================================================
    //  SHARED FLOW HELPERS
    // =========================================================================

    private static void createAccountFlow() throws BankException {
        System.out.println("\n--- Create Account ---");
        System.out.print("Customer ID (e.g. C001): ");
        String customerId = sc.nextLine().trim();
        System.out.print("Full Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();
        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Address: ");
        String address = sc.nextLine().trim();
        System.out.print("Account Type (Savings/Current): ");
        String accountType = sc.nextLine().trim();

        bankService.createAccount(customerId, name, username, password, phone, email, address, accountType);
    }

    private static void deleteAccountFlow() throws BankException {
        System.out.println("\n--- Delete Account ---");
        System.out.print("Account Number: ");
        String accountNumber = sc.nextLine().trim();
        bankService.deleteAccount(accountNumber);
    }

    private static void searchAccountFlow() throws BankException {
        System.out.println("\n--- Search Account ---");
        System.out.print("Account Number: ");
        String accountNumber = sc.nextLine().trim();
        Account acc = bankService.searchAccount(accountNumber);
        System.out.println(acc);
    }

    private static void depositFlow() throws BankException {
        System.out.print("Account Number: ");
        String accNo = sc.nextLine().trim();
        depositFlow(accNo);
    }

    private static void depositFlow(String accountNumber) throws BankException {
        System.out.print("Amount to deposit: ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        bankService.deposit(accountNumber, amount);
    }

    private static void withdrawFlow() throws BankException {
        System.out.print("Account Number: ");
        String accNo = sc.nextLine().trim();
        withdrawFlow(accNo);
    }

    private static void withdrawFlow(String accountNumber) throws BankException {
        System.out.print("Amount to withdraw: ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        bankService.withdraw(accountNumber, amount);
    }

    private static void transferFlow() throws BankException {
        System.out.print("From Account Number: ");
        String from = sc.nextLine().trim();
        transferFlow(from);
    }

    private static void transferFlow(String fromAccount) throws BankException {
        System.out.print("To Account Number: ");
        String to = sc.nextLine().trim();
        System.out.print("Amount to transfer: ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        bankService.transfer(fromAccount, to, amount);
    }

    private static void updateAccountFlow() throws BankException {
        System.out.println("\n--- Update Account Info ---");
        System.out.print("Account Number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.print("New Account Type (leave blank to skip): ");
        String newType = sc.nextLine().trim();
        System.out.print("New Status Active/Blocked (leave blank to skip): ");
        String newStatus = sc.nextLine().trim();
        bankService.updateAccountInfo(accountNumber,
                newType.isEmpty()   ? null : newType,
                newStatus.isEmpty() ? null : newStatus);
    }

    private static void updateCustomerInfoFlow(String customerId) throws BankException {
        System.out.println("\n--- Update My Info ---");
        System.out.print("New Name (leave blank to skip): ");
        String name = sc.nextLine().trim();
        System.out.print("New Phone (leave blank to skip): ");
        String phone = sc.nextLine().trim();
        System.out.print("New Email (leave blank to skip): ");
        String email = sc.nextLine().trim();
        System.out.print("New Address (leave blank to skip): ");
        String address = sc.nextLine().trim();
        bankService.updateCustomerInfo(customerId,
                name.isEmpty()    ? null : name,
                phone.isEmpty()   ? null : phone,
                email.isEmpty()   ? null : email,
                address.isEmpty() ? null : address);
    }

    private static void addStaffFlow() throws BankException {
        System.out.println("\n--- Add Staff ---");
        System.out.print("Staff ID (e.g. S001): ");
        String staffId = sc.nextLine().trim();
        System.out.print("Full Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();
        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.print("Designation (Cashier/Officer): ");
        String designation = sc.nextLine().trim();
        bankService.addStaff(staffId, name, username, password, phone, email, designation);
    }
}
