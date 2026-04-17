/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import exception.BankException;
import model.*;
import util.FileHandler;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Abir Karmokar
 */

public class BankService {

    // ─── File paths ───────────────────────────────────────────────────────────
    private static final String ADMIN_FILE    = "data/admins.csv";
    private static final String STAFF_FILE    = "data/staff.csv";
    private static final String CUSTOMER_FILE = "data/customers.csv";
    private static final String ACCOUNT_FILE  = "data/accounts.csv";

    // ─── In-memory lists ──────────────────────────────────────────────────────
    private List<Admin>    admins    = new ArrayList<>();
    private List<Staff>    staffList = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Account>  accounts  = new ArrayList<>();

    // ─── Constructor: load all data from disk ─────────────────────────────────
    public BankService() {
        loadAll();
    }

    // =========================================================================
    //  DATA LOADING / SAVING
    // =========================================================================

    private void loadAll() {
        for (String line : FileHandler.readLines(ADMIN_FILE)) {
            Admin a = Admin.fromCsv(line);
            if (a != null) admins.add(a);
        }
        for (String line : FileHandler.readLines(STAFF_FILE)) {
            Staff s = Staff.fromCsv(line);
            if (s != null) staffList.add(s);
        }
        for (String line : FileHandler.readLines(CUSTOMER_FILE)) {
            Customer c = Customer.fromCsv(line);
            if (c != null) customers.add(c);
        }
        for (String line : FileHandler.readLines(ACCOUNT_FILE)) {
            Account acc = Account.fromCsv(line);
            if (acc != null) accounts.add(acc);
        }
    }

    private void saveAdmins() {
        List<String> lines = new ArrayList<>();
        for (Admin a : admins) lines.add(a.toCsv());
        FileHandler.writeLines(ADMIN_FILE, lines);
    }

    private void saveStaff() {
        List<String> lines = new ArrayList<>();
        for (Staff s : staffList) lines.add(s.toCsv());
        FileHandler.writeLines(STAFF_FILE, lines);
    }

    private void saveCustomers() {
        List<String> lines = new ArrayList<>();
        for (Customer c : customers) lines.add(c.toCsv());
        FileHandler.writeLines(CUSTOMER_FILE, lines);
    }

    private void saveAccounts() {
        List<String> lines = new ArrayList<>();
        for (Account acc : accounts) lines.add(acc.toCsv());
        FileHandler.writeLines(ACCOUNT_FILE, lines);
    }

    // =========================================================================
    //  LOGIN
    // =========================================================================

    /**
     * Authenticate a user.
     * @return the matched User object (Admin, Staff, or Customer), or null if not found.
     */
    public User login(String username, String password) {
        for (Admin a : admins) {
            if (a.getUsername().equals(username) && a.getPassword().equals(password)) return a;
        }
        for (Staff s : staffList) {
            if (s.getUsername().equals(username) && s.getPassword().equals(password)) return s;
        }
        for (Customer c : customers) {
            if (c.getUsername().equals(username) && c.getPassword().equals(password)) return c;
        }
        return null;
    }

    // =========================================================================
    //  ACCOUNT MANAGEMENT  (Admin / Staff)
    // =========================================================================

    /** Create a new bank account AND the linked customer. (Admin & Staff) */
    public void createAccount(String customerId, String name, String username, String password,
                              String phone, String email, String address,
                              String accountType) throws BankException {

        // Validate uniqueness
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) throw new BankException("Customer ID already exists: " + customerId);
            if (c.getUsername().equals(username))     throw new BankException("Username already taken: " + username);
        }

        String accountNumber = generateAccountNumber();
        String today = LocalDate.now().toString();

        Customer customer = new Customer(customerId, name, username, password, phone, email, address, accountNumber);
        Account  account  = new Account(accountNumber, customerId, accountType, 0.0, "Active", today);

        customers.add(customer);
        accounts.add(account);

        saveCustomers();
        saveAccounts();

        System.out.println("Account created successfully. Account Number: " + accountNumber);
    }

    /** Delete a bank account AND the linked customer. (Admin only) */
    public void deleteAccount(String accountNumber) throws BankException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new BankException("Account not found: " + accountNumber);

        // Remove customer
        customers.removeIf(c -> c.getAccountNumber().equals(accountNumber));
        accounts.remove(account);

        saveCustomers();
        saveAccounts();

        System.out.println("Account " + accountNumber + " deleted successfully.");
    }

    // =========================================================================
    //  VIEW / SEARCH
    // =========================================================================

    /** View all accounts. (Admin & Staff) */
    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("\n===== ALL ACCOUNTS =====");
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }

    /** Search account by account number. (Admin, Staff, Customer-own) */
    public Account searchAccount(String accountNumber) throws BankException {
        Account acc = findAccount(accountNumber);
        if (acc == null) throw new BankException("Account not found: " + accountNumber);
        return acc;
    }

    // =========================================================================
    //  TRANSACTIONS  (Staff & Customer)
    // =========================================================================

    /** Deposit money into an account. */
    public void deposit(String accountNumber, double amount) throws BankException {
        if (amount <= 0) throw new BankException("Deposit amount must be positive.");
        Account account = getActiveAccount(accountNumber);
        account.deposit(amount);
        saveAccounts();
        System.out.printf("Deposited %.2f to account %s. New balance: %.2f%n",
                amount, accountNumber, account.getBalance());
    }

    /** Withdraw money from an account. */
    public void withdraw(String accountNumber, double amount) throws BankException {
        if (amount <= 0) throw new BankException("Withdrawal amount must be positive.");
        Account account = getActiveAccount(accountNumber);
        if (!account.withdraw(amount)) {
            throw new BankException("Insufficient balance. Available: " + account.getBalance());
        }
        saveAccounts();
        System.out.printf("Withdrawn %.2f from account %s. New balance: %.2f%n",
                amount, accountNumber, account.getBalance());
    }

    /** Transfer money between two accounts. */
    public void transfer(String fromAccountNumber, String toAccountNumber, double amount) throws BankException {
        if (amount <= 0) throw new BankException("Transfer amount must be positive.");
        if (fromAccountNumber.equals(toAccountNumber)) throw new BankException("Cannot transfer to the same account.");

        Account from = getActiveAccount(fromAccountNumber);
        Account to   = getActiveAccount(toAccountNumber);

        if (!from.withdraw(amount)) {
            throw new BankException("Insufficient balance in source account. Available: " + from.getBalance());
        }
        to.deposit(amount);
        saveAccounts();
        System.out.printf("Transferred %.2f from %s to %s.%n", amount, fromAccountNumber, toAccountNumber);
    }

    // =========================================================================
    //  UPDATE ACCOUNT INFO
    // =========================================================================

    /**
     * Update customer personal info.
     * Pass null for any field to leave it unchanged.
     */
    public void updateCustomerInfo(String customerId, String newName, String newPhone,
                                   String newEmail, String newAddress) throws BankException {
        Customer customer = findCustomerById(customerId);
        if (customer == null) throw new BankException("Customer not found: " + customerId);

        if (newName    != null && !newName.isEmpty())    customer.setName(newName);
        if (newPhone   != null && !newPhone.isEmpty())   customer.setPhone(newPhone);
        if (newEmail   != null && !newEmail.isEmpty())   customer.setEmail(newEmail);
        if (newAddress != null && !newAddress.isEmpty()) customer.setAddress(newAddress);

        saveCustomers();
        System.out.println("Customer info updated for: " + customerId);
    }

    /** Update account type or status. (Admin / Staff) */
    public void updateAccountInfo(String accountNumber, String newType, String newStatus) throws BankException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new BankException("Account not found: " + accountNumber);

        if (newType   != null && !newType.isEmpty())   account.setAccountType(newType);
        if (newStatus != null && !newStatus.isEmpty()) account.setStatus(newStatus);

        saveAccounts();
        System.out.println("Account updated: " + accountNumber);
    }

    // =========================================================================
    //  VIEW BALANCE
    // =========================================================================

    public double viewBalance(String accountNumber) throws BankException {
        Account account = findAccount(accountNumber);
        if (account == null) throw new BankException("Account not found: " + accountNumber);
        return account.getBalance();
    }

    // =========================================================================
    //  REPORTS  (Admin only)
    // =========================================================================

    public void generateReport() {
        int totalAccounts  = accounts.size();
        int activeAccounts = 0;
        int blockedAccounts = 0;
        double totalBalance = 0;

        for (Account acc : accounts) {
            if ("Active".equalsIgnoreCase(acc.getStatus()))   activeAccounts++;
            if ("Blocked".equalsIgnoreCase(acc.getStatus())) blockedAccounts++;
            totalBalance += acc.getBalance();
        }

        System.out.println("\n========== BANK REPORT ==========");
        System.out.println("Total Accounts  : " + totalAccounts);
        System.out.println("Active Accounts : " + activeAccounts);
        System.out.println("Blocked Accounts: " + blockedAccounts);
        System.out.println("Total Customers : " + customers.size());
        System.out.println("Total Staff     : " + staffList.size());
        System.out.printf ("Total Balance   : %.2f%n", totalBalance);
        System.out.println("==================================");
    }

    // =========================================================================
    //  ADMIN: STAFF MANAGEMENT
    // =========================================================================

    /** Add a new staff member. (Admin only) */
    public void addStaff(String staffId, String name, String username, String password,
                         String phone, String email, String designation) throws BankException {
        for (Staff s : staffList) {
            if (s.getStaffId().equals(staffId)) throw new BankException("Staff ID already exists: " + staffId);
            if (s.getUsername().equals(username)) throw new BankException("Username already taken: " + username);
        }
        Staff staff = new Staff(staffId, name, username, password, phone, email, designation);
        staffList.add(staff);
        saveStaff();
        System.out.println("Staff added: " + staffId);
    }

    /** View all staff. (Admin only) */
    public void viewAllStaff() {
        if (staffList.isEmpty()) {
            System.out.println("No staff found.");
            return;
        }
        System.out.println("\n===== ALL STAFF =====");
        for (Staff s : staffList) System.out.println(s);
    }

    // =========================================================================
    //  HELPERS / UTILITIES
    // =========================================================================

    private Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) return acc;
        }
        return null;
    }

    private Account getActiveAccount(String accountNumber) throws BankException {
        Account acc = findAccount(accountNumber);
        if (acc == null) throw new BankException("Account not found: " + accountNumber);
        if (!"Active".equalsIgnoreCase(acc.getStatus())) throw new BankException("Account is not active: " + accountNumber);
        return acc;
    }

    private Customer findCustomerById(String customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) return c;
        }
        return null;
    }

    /** Auto-generate account number based on current count. */
    private String generateAccountNumber() {
        return String.format("ACC%04d", accounts.size() + 1);
    }
}
