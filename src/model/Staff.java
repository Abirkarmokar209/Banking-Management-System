/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Abir Karmokar
 */
public class Staff extends User {
    private String staffId;
    private String designation;

    public Staff(String staffId, String name, String username, String password, String phone, String email, String designation) {
        super(name, username, password, phone, email, "Staff");
        this.staffId = staffId;
        this.designation = designation;
    }

    @Override
    public String getId() { return staffId; }

    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    @Override
    public String toString() {
        return "Staff ID: " + staffId + ", " + super.toString() + ", Designation: " + designation;
    }

    // Serialize to CSV line
    public String toCsv() {
        return staffId + "," + name + "," + username + "," + password + "," + phone + "," + email + "," + designation + "," + role;
    }

    // Deserialize from CSV line
    public static Staff fromCsv(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length < 8) return null;
        return new Staff(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]);
    }
}