package com.nursery.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    private static final String URL = "jdbc:sqlite:nursery.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT UNIQUE NOT NULL," +
                "password TEXT NOT NULL," +
                "role TEXT NOT NULL" +
                ");";

        String createPlantsTable = "CREATE TABLE IF NOT EXISTS plants (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "category TEXT," +
                "price REAL NOT NULL," +
                "quantity INTEGER NOT NULL" +
                ");";

        String createSalesTable = "CREATE TABLE IF NOT EXISTS sales (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER," +
                "total REAL NOT NULL," +
                "date TEXT NOT NULL," +
                "FOREIGN KEY (user_id) REFERENCES users(id)" +
                ");";

        String createSaleItemsTable = "CREATE TABLE IF NOT EXISTS sale_items (" +
                "sale_id INTEGER," +
                "plant_id INTEGER," +
                "quantity INTEGER NOT NULL," +
                "price REAL NOT NULL," +
                "FOREIGN KEY (sale_id) REFERENCES sales(id)," +
                "FOREIGN KEY (plant_id) REFERENCES plants(id)" +
                ");";

        String createSuppliersTable = "CREATE TABLE IF NOT EXISTS suppliers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "contact TEXT" +
                ");";

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(createUsersTable);
            stmt.execute(createPlantsTable);
            stmt.execute(createSalesTable);
            stmt.execute(createSaleItemsTable);
            stmt.execute(createSuppliersTable);

            // Add default admin if not exists
            stmt.execute("INSERT OR IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'ADMIN')");
            stmt.execute("INSERT OR IGNORE INTO users (username, password, role) VALUES ('staff', 'staff123', 'STAFF')");
            
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
}
