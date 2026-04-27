package com.nursery.model;

public class CustomerUser extends BaseUser {
    public CustomerUser(String username, String password) {
        super(username, password, "CUSTOMER");
    }

    @Override
    public void showPersonalizedWelcome() {
        System.out.println("Welcome to our Nursery, " + getUsername() + "! Hope you find the perfect plant.");
    }
}
