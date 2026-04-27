package com.nursery.dao;

import com.nursery.model.Sale;
import com.nursery.model.SaleItem;
import java.sql.*;
import java.util.List;

public class SaleDAO {
    public void recordSale(Sale sale, List<SaleItem> items) {
        String insertSale = "INSERT INTO sales (user_id, total, date) VALUES (?, ?, ?)";
        String insertItem = "INSERT INTO sale_items (sale_id, plant_id, quantity, price) VALUES (?, ?, ?, ?)";
        String updateStock = "UPDATE plants SET quantity = quantity - ? WHERE id = ?";

        try (Connection conn = DatabaseHelper.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pstmtSale = conn.prepareStatement(insertSale, Statement.RETURN_GENERATED_KEYS);
                    PreparedStatement pstmtItem = conn.prepareStatement(insertItem);
                    PreparedStatement pstmtStock = conn.prepareStatement(updateStock)) {

                pstmtSale.setInt(1, sale.getUserId());
                pstmtSale.setDouble(2, sale.getTotal());
                pstmtSale.setString(3, sale.getDate());
                pstmtSale.executeUpdate();

                ResultSet generatedKeys = pstmtSale.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int saleId = generatedKeys.getInt(1);
                    for (SaleItem item : items) {
                        pstmtItem.setInt(1, saleId);
                        pstmtItem.setInt(2, item.getPlantId());
                        pstmtItem.setInt(3, item.getQuantity());
                        pstmtItem.setDouble(4, item.getPrice());
                        pstmtItem.addBatch();

                        pstmtStock.setInt(1, item.getQuantity());
                        pstmtStock.setInt(2, item.getPlantId());
                        pstmtStock.addBatch();
                    }
                    pstmtItem.executeBatch();
                    pstmtStock.executeBatch();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.err.println("Error recording sale: " + e.getMessage());
        }
    }

    public void printSalesReport() {
        String sql = "SELECT s.id, u.username, s.total, s.date FROM sales s JOIN users u ON s.user_id = u.id";
        try (Connection conn = DatabaseHelper.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Sales Report ---");
            System.out.printf("%-5s %-15s %-10s %-15s\n", "ID", "Sold By", "Total", "Date");
            while (rs.next()) {
                System.out.printf("%-5d %-15s %-10.2f %-15s\n", rs.getInt("id"), rs.getString("username"),
                        rs.getDouble("total"), rs.getString("date"));
            }
        } catch (SQLException e) {
            System.err.println("Error generating report: " + e.getMessage());
        }
    }
}
