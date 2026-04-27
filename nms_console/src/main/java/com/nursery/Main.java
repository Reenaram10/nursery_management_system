package com.nursery;

import com.nursery.dao.DatabaseHelper;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Nursery Management System");
        DatabaseHelper.initializeDatabase();

        com.nursery.ui.MenuHandler menu = new com.nursery.ui.MenuHandler();
        menu.start();
    }
}
