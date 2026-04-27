package com.nursery.model;

public class StaffUser extends BaseUser {
    public StaffUser(String username, String password) {
        super(username, password, "STAFF");
    }

    @Override
    public void showPersonalizedWelcome() {
        System.out.println("Hello, Staff Member " + getUsername() + ". Ready for inventory management?");
    }
}
