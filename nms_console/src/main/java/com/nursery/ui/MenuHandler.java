package com.nursery.ui;

import com.nursery.dao.PlantDAO;
import com.nursery.dao.SaleDAO;
import com.nursery.dao.UserDAO;
import com.nursery.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuHandler {
    private final Scanner scanner = new Scanner(System.in);
    private final UserDAO userDAO = new UserDAO();
    private final PlantDAO plantDAO = new PlantDAO();
    private final SaleDAO saleDAO = new SaleDAO();
    private User currentUser;

    public void start() {
        while (true) {
            System.out.println("\n=== Nursery Management System ===");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                login();
                if (currentUser != null) {
                    showDashboard();
                }
            } else if (choice.equals("2")) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        currentUser = userDAO.login(username, password);
        if (currentUser == null) {
            System.out.println("Login failed. Invalid credentials.");
        } else {
            System.out.println("Login successful! Welcome, " + currentUser.getRole() + " " + currentUser.getUsername());
        }
    }

    private void showDashboard() {
        while (currentUser != null) {
            System.out.println("\n--- Dashboard (" + currentUser.getRole() + ") ---");
            if (currentUser.getRole().equals("ADMIN")) {
                showAdminMenu();
            } else if (currentUser.getRole().equals("STAFF")) {
                showStaffMenu();
            } else {
                showCustomerMenu();
            }
            break; // Logic for logout will go here
        }
    }

    private void showAdminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. View All Plants");
            System.out.println("2. Add Plant");
            System.out.println("3. Update Plant");
            System.out.println("4. Delete Plant");
            System.out.println("5. View Sales Report");
            System.out.println("6. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewPlants();
                    break;
                case "2":
                    addPlant();
                    break;
                case "3":
                    updatePlant();
                    break;
                case "4":
                    deletePlant();
                    break;
                case "5":
                    saleDAO.printSalesReport();
                    break;
                case "6":
                    currentUser = null;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void showStaffMenu() {
        while (true) {
            System.out.println("\nStaff Menu:");
            System.out.println("1. View Plants");
            System.out.println("2. Register Sale");
            System.out.println("3. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewPlants();
                    break;
                case "2":
                    registerSale();
                    break;
                case "3":
                    currentUser = null;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void showCustomerMenu() {
        while (true) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. Browse Plants");
            System.out.println("2. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewPlants();
                    break;
                case "2":
                    currentUser = null;
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void viewPlants() {
        List<Plant> plants = plantDAO.getAllPlants();
        System.out.println("\n--- Plant Inventory ---");
        System.out.printf("%-5s %-20s %-15s %-10s %-10s\n", "ID", "Name", "Category", "Price", "Qty");
        for (Plant p : plants) {
            System.out.printf("%-5d %-20s %-15s %-10.2f %-10d\n", p.getId(), p.getName(), p.getCategory(), p.getPrice(),
                    p.getQuantity());
        }
    }

    private void addPlant() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String cat = scanner.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());
        plantDAO.addPlant(new Plant(0, name, cat, price, qty));
        System.out.println("Plant added successfully.");
    }

    private void updatePlant() {
        System.out.print("Enter Plant ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("New Name: ");
        String name = scanner.nextLine();
        System.out.print("New Category: ");
        String cat = scanner.nextLine();
        System.out.print("New Price: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("New Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());
        plantDAO.updatePlant(new Plant(id, name, cat, price, qty));
        System.out.println("Plant updated.");
    }

    private void deletePlant() {
        System.out.print("Enter Plant ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        plantDAO.deletePlant(id);
        System.out.println("Plant deleted.");
    }

    private void registerSale() {
        viewPlants();
        System.out.print("Enter Plant ID to sell: ");
        int pid = Integer.parseInt(scanner.nextLine());
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());

        List<Plant> plants = plantDAO.getAllPlants();
        Plant target = null;
        for (Plant p : plants) {
            if (p.getId() == pid) {
                target = p;
                break;
            }
        }

        if (target != null && target.getQuantity() >= qty) {
            double total = target.getPrice() * qty;
            List<SaleItem> items = new ArrayList<>();
            items.add(new SaleItem(0, pid, qty, target.getPrice()));
            saleDAO.recordSale(new Sale(0, currentUser.getId(), total, java.time.LocalDate.now().toString()), items);
            System.out.println("Sale registered! Total: " + total);
        } else {
            System.out.println("Insufficient stock or invalid ID.");
        }
    }
}
