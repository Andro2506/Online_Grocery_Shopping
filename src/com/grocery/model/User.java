package com.grocery.model;

import java.io.Serializable;

/**
 * Represents a row in the users table.
 * Used both for customers (user_role = "customer") and
 * administrators (user_role = "admin").
 */
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String ROLE_CUSTOMER = "customer";
    public static final String ROLE_ADMIN = "admin";

    private int userId;
    private String username;
    private String password;
    private String email;
    private String fullName;
    private String contact;
    private String address;
    private String userRole;

    public User() {
    }

    public User(int userId, String username, String password, String email,
                String fullName, String contact, String address, String userRole) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.contact = contact;
        this.address = address;
        this.userRole = userRole;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public boolean isAdmin() {
        return ROLE_ADMIN.equalsIgnoreCase(userRole);
    }

    public boolean isCustomer() {
        return ROLE_CUSTOMER.equalsIgnoreCase(userRole);
    }
}
