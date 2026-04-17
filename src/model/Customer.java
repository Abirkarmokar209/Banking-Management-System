/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Abir Karmokar
 */
public class Customer extends User {
    private String customerId;
    private String address;
    private String accountNumber;

    public Customer(String customerId, String name, String username, String password,
                    String phone, String email, String address, String accountNumber) {
        super(name, username, password, phone, email, "Customer");
        this.customerId = customerId;
        this.address = address;
        this.accountNumber = accountNumber;
    }

    @Override
    public String getId() { return customerId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    @Override
    public String toString() {
        return "Customer ID: " + customerId + ", " + super.toString()
                + ", Address: " + address + ", Account No: " + accountNumber;
    }

    // Serialize to CSV line
    public String toCsv() {
        return customerId + "," + name + "," + username + "," + password + ","
                + phone + "," + email + "," + address + "," + accountNumber + "," + role;
    }

    // Deserialize from CSV line
    public static Customer fromCsv(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length < 9) return null;
        return new Customer(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]);
    }
}