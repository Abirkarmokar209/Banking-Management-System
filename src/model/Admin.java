/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Abir Karmokar
 */
public class Admin extends User {
    private String adminId;

    public Admin(String adminId, String name, String username, String password, String phone, String email) {
        super(name, username, password, phone, email, "Admin");
        this.adminId = adminId;
    }

    @Override
    public String getId() { return adminId; }

    public String getAdminId() { return adminId; }
    public void setAdminId(String adminId) { this.adminId = adminId; }

    @Override
    public String toString() {
        return "Admin ID: " + adminId + ", " + super.toString();
    }

    // Serialize to CSV line
    public String toCsv() {
        return adminId + "," + name + "," + username + "," + password + "," + phone + "," + email + "," + role;
    }

    // Deserialize from CSV line
    public static Admin fromCsv(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length < 7) return null;
        return new Admin(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
    }
}

