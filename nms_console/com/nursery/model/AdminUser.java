package com.nursery.model;

public class AdminUser extends BaseUser {
    public AdminUser(String username, String password) {
        super(username, password, "ADMIN");
    }

    @Override
    public void showPersonalizedWelcome() {
        System.out.println("Welcome, Administrator " + getUsername() + ". System diagnostics normal.");
    }
}
