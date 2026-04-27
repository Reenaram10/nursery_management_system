package com.nursery.ui;

import com.nursery.model.*;
import com.nursery.service.*;
import com.nursery.util.FileIOHandler;
import java.util.*;

public class ConsoleMenu {
    private final Scanner sc = new Scanner(System.in);
    private final InventoryManager im = new InventoryManager();
    private final SalesManager sm = new SalesManager();
    private final ReportGenerator rg = new ReportGenerator();
    private BaseUser currentUser;

    public void launch() {
        seedUsers();
        while (true) {
            System.out.println("\n===== Nursery Management System (V2) =====");
            System.out.println("1. Login\n2. Register\n3. Exit");
            System.out.print("Select: ");
            String choice = sc.nextLine();
            if (choice.equals("1"))
                login();
            else if (choice.equals("2"))
                register();
            else if (choice.equals("3"))
                break;
        }
    }

    private void seedUsers() {
        List<String> userLines = FileIOHandler.readLines("users.txt");
        if (userLines.isEmpty()) {
            FileIOHandler.saveLines("users.txt", List.of("admin,admin123,ADMIN", "staff,staff123,STAFF"), false);
        }
    }

    private void login() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        List<String> userLines = FileIOHandler.readLines("users.txt");
        for (String line : userLines) {
            String[] pts = line.split(",");
            if (pts[0].equals(u) && pts[1].equals(p)) {
                if (pts[2].equals("ADMIN"))
                    currentUser = new AdminUser(u, p);
                else if (pts[2].equals("STAFF"))
                    currentUser = new StaffUser(u, p);
                else
                    currentUser = new CustomerUser(u, p);

                currentUser.showPersonalizedWelcome();
                showSubMenu();
                return;
            }
        }
        System.out.println("Invalid login.");
    }

    private void register() {
        System.out.print("Choose Username: ");
        String u = sc.nextLine();
        System.out.print("Choose Password: ");
        String p = sc.nextLine();

        // Check if user already exists
        List<String> userLines = FileIOHandler.readLines("users.txt");
        for (String line : userLines) {
            if (line.startsWith(u + ",")) {
                System.out.println("Username already exists!");
                return;
            }
        }

        String newUser = String.format("%s,%s,CUSTOMER", u, p);

        System.out.println("Register as: 1. Customer  2. Admin (Requires Passcode)");
        System.out.print("Choice: ");
        String roleChoice = sc.nextLine();

        if (roleChoice.equals("2")) {
            System.out.print("Enter Admin Passcode: ");
            String code = sc.nextLine();
            if (code.equals("admin789")) {
                newUser = String.format("%s,%s,ADMIN", u, p);
                System.out.println("Admin registration successful!");
            } else {
                System.out.println("Invalid passcode! Defaulting to Customer role.");
            }
        }

        FileIOHandler.saveLines("users.txt", List.of(newUser), true);
        System.out.println("Registration successful! You can now login.");
    }

    private void showSubMenu() {
        while (currentUser != null) {
            System.out.println("\n--- " + currentUser.getRole() + " Options ---");
            System.out.println("1. View Inventory");
            if (currentUser instanceof AdminUser) {
                System.out.println("2. Add Plant\n3. Add Tool\n4. View Reports\n5. Logout");
            } else if (currentUser instanceof StaffUser) {
                System.out.println("2. Register Sale\n3. Logout");
            } else {
                System.out.println("2. Buy Item\n3. Logout");
            }

            System.out.print("Choice: ");
            String c = sc.nextLine();
            handleChoice(c);
        }
    }

    private void handleChoice(String c) {
        if (c.equals("1"))
            rg.generateInventorySummary(im);
        else if (currentUser instanceof AdminUser && c.equals("2"))
            addPlant();
        else if (currentUser instanceof AdminUser && c.equals("3"))
            addTool();
        else if (currentUser instanceof AdminUser && c.equals("4"))
            rg.generateSalesReport();
        else if (currentUser instanceof AdminUser && c.equals("5"))
            currentUser = null;
        else if (currentUser instanceof StaffUser && c.equals("2"))
            registerSale();
        else if (currentUser instanceof StaffUser && c.equals("3"))
            currentUser = null;
        else if (currentUser instanceof CustomerUser && c.equals("2"))
            registerSale();
        else if (currentUser instanceof CustomerUser && c.equals("3"))
            currentUser = null;
    }

    private void addPlant() {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String n = sc.nextLine();
        System.out.print("Price: ");
        double p = Double.parseDouble(sc.nextLine());
        System.out.print("Qty: ");
        int q = Integer.parseInt(sc.nextLine());
        im.addItem(new Plant(id, n, p, q, "Universal", "Healthy"));
        System.out.println("Plant added.");
    }

    private void addTool() {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Name: ");
        String n = sc.nextLine();
        System.out.print("Price: ");
        double p = Double.parseDouble(sc.nextLine());
        System.out.print("Qty: ");
        int q = Integer.parseInt(sc.nextLine());
        im.addItem(new GardenTool(id, n, p, q, "Steel", "Hand Tool"));
        System.out.println("Tool added.");
    }

    private void registerSale() {
        System.out.print("Enter Item ID: ");
        String id = sc.nextLine();
        BaseItem item = null;
        for (var i : im.getAllItems())
            if (i.getId().equals(id))
                item = i;

        if (item != null) {
            System.out.print("Quantity: ");
            int q = Integer.parseInt(sc.nextLine());
            if (sm.processSale(item, q, currentUser.getUsername())) {
                System.out.println("Transaction Successful!");
            } else {
                System.out.println("Transaction Failed (Stock issue).");
            }
        } else
            System.out.println("Item not found.");
    }
}
