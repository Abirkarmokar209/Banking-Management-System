/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Abir Karmokar
 */
public abstract class User {
    protected String name;
    protected String username;
    protected String password;
    protected String phone;
    protected String email;
    protected String role;

    public User(String name, String username, String password, String phone, String email, String role) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.email = email;
        this.role = role;
    }

    // Getters
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getRole() { return role; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }

    public abstract String getId();

    @Override
    public String toString() {
        return "Name: " + name + ", Username: " + username + ", Phone: " + phone + ", Email: " + email + ", Role: " + role;
    }
}