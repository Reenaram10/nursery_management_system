package com.nursery.dao;

import com.nursery.model.Plant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlantDAO {
    public void addPlant(Plant plant) {
        String sql = "INSERT INTO plants (name, category, price, quantity) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, plant.getName());
            pstmt.setString(2, plant.getCategory());
            pstmt.setDouble(3, plant.getPrice());
            pstmt.setInt(4, plant.getQuantity());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding plant: " + e.getMessage());
        }
    }

    public List<Plant> getAllPlants() {
        List<Plant> plants = new ArrayList<>();
        String sql = "SELECT * FROM plants";
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                plants.add(new Plant(rs.getInt("id"), rs.getString("name"), rs.getString("category"), rs.getDouble("price"), rs.getInt("quantity")));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching plants: " + e.getMessage());
        }
        return plants;
    }

    public void updatePlant(Plant plant) {
        String sql = "UPDATE plants SET name = ?, category = ?, price = ?, quantity = ? WHERE id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, plant.getName());
            pstmt.setString(2, plant.getCategory());
            pstmt.setDouble(3, plant.getPrice());
            pstmt.setInt(4, plant.getQuantity());
            pstmt.setInt(5, plant.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating plant: " + e.getMessage());
        }
    }

    public void deletePlant(int id) {
        String sql = "DELETE FROM plants WHERE id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting plant: " + e.getMessage());
        }
    }
}
