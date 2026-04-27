package com.nursery.model;

public class SaleItem {
    private int saleId;
    private int plantId;
    private int quantity;
    private double price;

    public SaleItem(int saleId, int plantId, int quantity, double price) {
        this.saleId = saleId;
        this.plantId = plantId;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters
    public int getSaleId() {
        return saleId;
    }

    public int getPlantId() {
        return plantId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}
