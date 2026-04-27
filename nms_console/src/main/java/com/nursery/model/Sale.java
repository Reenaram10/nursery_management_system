package com.nursery.model;

public class Sale {
    private int id;
    private int userId;
    private double total;
    private String date;

    public Sale(int id, int userId, double total, String date) {
        this.id = id;
        this.userId = userId;
        this.total = total;
        this.date = date;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public double getTotal() {
        return total;
    }

    public String getDate() {
        return date;
    }
}
