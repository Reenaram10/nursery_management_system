import java.util.*;

public class NurseryApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static String currentUser;
    private static String currentRole;

    public static void main(String[] args) {
        DataStore.initialize();
        System.out.println("Welcome to the Simple Nursery Management System");

        while (true) {
            System.out.println("\n1. Login\n2. Exit");
            System.out.print("Select: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                if (login()) {
                    showMenu();
                }
            } else if (choice.equals("2")) {
                break;
            }
        }
    }

    private static boolean login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        List<String> users = DataStore.readAllLines("users.txt");
        for (String line : users) {
            String[] parts = line.split(",");
            if (parts[0].equals(username) && parts[1].equals(password)) {
                currentUser = username;
                currentRole = parts[2];
                System.out.println("Login successful! Welcome " + username);
                return true;
            }
        }
        System.out.println("Invalid credentials.");
        return false;
    }

    private static void showMenu() {
        while (currentUser != null) {
            System.out.println("\n--- " + currentRole + " Menu ---");
            System.out.println("1. View Plants");
            if (currentRole.equals("ADMIN")) {
                System.out.println("2. Add Plant");
                System.out.println("3. View Sales Report");
                System.out.println("4. Logout");
            } else if (currentRole.equals("STAFF")) {
                System.out.println("2. Record Sale");
                System.out.println("3. Logout");
            } else {
                System.out.println("2. Logout");
            }

            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            if (choice.equals("1"))
                viewPlants();
            else if (currentRole.equals("ADMIN") && choice.equals("2"))
                addPlant();
            else if (currentRole.equals("ADMIN") && choice.equals("3"))
                viewSalesReport();
            else if (currentRole.equals("STAFF") && choice.equals("2"))
                recordSale();
            else if ((currentRole.equals("ADMIN") && choice.equals("4")) ||
                    (currentRole.equals("STAFF") && choice.equals("3")) ||
                    (currentRole.equals("CUSTOMER") && choice.equals("2"))) {
                currentUser = null;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void viewPlants() {
        List<String> plants = DataStore.readAllLines("plants.txt");
        System.out.println("\n--- Plant Inventory ---");
        System.out.printf("%-20s %-15s %-10s %-10s\n", "Name", "Category", "Price", "Qty");
        for (String line : plants) {
            String[] p = line.split(",");
            System.out.printf("%-20s %-15s %-10s %-10s\n", p[0], p[1], p[2], p[3]);
        }
    }

    private static void addPlant() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String cat = scanner.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());

        DataStore.savePlant(name, cat, price, qty);
        System.out.println("Plant added.");
    }

    private static void recordSale() {
        viewPlants();
        System.out.print("Enter Plant Name to sell: ");
        String name = scanner.nextLine();
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine());

        List<String> plants = DataStore.readAllLines("plants.txt");
        boolean found = false;
        for (int i = 0; i < plants.size(); i++) {
            String[] p = plants.get(i).split(",");
            if (p[0].equalsIgnoreCase(name)) {
                int currentQty = Integer.parseInt(p[3]);
                if (currentQty >= qty) {
                    double total = Double.parseDouble(p[2]) * qty;
                    p[3] = String.valueOf(currentQty - qty);
                    plants.set(i, String.join(",", p));
                    DataStore.updatePlants(plants);
                    DataStore.saveSale(currentUser, total, new Date().toString());
                    System.out.println("Sale recorded! Total: " + total);
                    found = true;
                } else {
                    System.out.println("Insufficient stock.");
                }
                break;
            }
        }
        if (!found)
            System.out.println("Plant not found.");
    }

    private static void viewSalesReport() {
        List<String> sales = DataStore.readAllLines("sales.txt");
        System.out.println("\n--- Sales Report ---");
        System.out.printf("%-15s %-10s %-30s\n", "User", "Total", "Date");
        for (String line : sales) {
            String[] s = line.split(",");
            System.out.printf("%-15s %-10s %-30s\n", s[0], s[1], s[2]);
        }
    }
}
