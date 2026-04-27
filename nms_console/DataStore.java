import java.io.*;
import java.util.*;

public class DataStore {
    private static final String PLANTS_FILE = "plants.txt";
    private static final String USERS_FILE = "users.txt";
    private static final String SALES_FILE = "sales.txt";

    public static void initialize() {
        createFileIfNotExists(PLANTS_FILE);
        createFileIfNotExists(USERS_FILE);
        createFileIfNotExists(SALES_FILE);

        // Add default users if users.txt is empty
        if (readAllLines(USERS_FILE).isEmpty()) {
            saveUser("admin", "admin123", "ADMIN");
            saveUser("staff", "staff123", "STAFF");
        }
    }

    private static void createFileIfNotExists(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Error creating file: " + filename);
            }
        }
    }

    public static List<String> readAllLines(String filename) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + filename);
        }
        return lines;
    }

    public static void saveUser(String username, String password, String role) {
        try (PrintWriter out = new PrintWriter(new FileWriter(USERS_FILE, true))) {
            out.println(username + "," + password + "," + role);
        } catch (IOException e) {
            System.err.println("Error saving user.");
        }
    }

    public static void savePlant(String name, String category, double price, int quantity) {
        try (PrintWriter out = new PrintWriter(new FileWriter(PLANTS_FILE, true))) {
            out.println(name + "," + category + "," + price + "," + quantity);
        } catch (IOException e) {
            System.err.println("Error saving plant.");
        }
    }

    public static void updatePlants(List<String> plants) {
        try (PrintWriter out = new PrintWriter(new FileWriter(PLANTS_FILE))) {
            for (String p : plants) {
                out.println(p);
            }
        } catch (IOException e) {
            System.err.println("Error updating plants.");
        }
    }

    public static void saveSale(String user, double total, String date) {
        try (PrintWriter out = new PrintWriter(new FileWriter(SALES_FILE, true))) {
            out.println(user + "," + total + "," + date);
        } catch (IOException e) {
            System.err.println("Error saving sale.");
        }
    }
}
