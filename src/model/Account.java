/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Abir Karmokar
 */
public class Account {
    private String accountNumber;
    private String customerId;
    private String accountType;   // Savings / Current
    private double balance;
    private String status;        // Active / Blocked
    private String createdDate;

    public Account(String accountNumber, String customerId, String accountType,
                   double balance, String status, String createdDate) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
        this.createdDate = createdDate;
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getCustomerId() { return customerId; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public String getStatus() { return status; }
    public String getCreatedDate() { return createdDate; }

    // Setters
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    public void setBalance(double balance) { this.balance = balance; }
    public void setStatus(String status) { this.status = status; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    // Deposit
    public void deposit(double amount) {
        this.balance += amount;
    }

    // Withdraw
    public boolean withdraw(double amount) {
        if (amount > this.balance) return false;
        this.balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Account No: %s | Customer ID: %s | Type: %s | Balance: %.2f | Status: %s | Created: %s",
                accountNumber, customerId, accountType, balance, status, createdDate);
    }

    // Serialize to CSV line
    public String toCsv() {
        return accountNumber + "," + customerId + "," + accountType + "," + balance + "," + status + "," + createdDate;
    }

    // Deserialize from CSV line
    public static Account fromCsv(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length < 6) return null;
        return new Account(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), parts[4], parts[5]);
    }
}
