package com.nursery.model;

public class Plant extends BaseItem {
    private String category;
    private String growthStage;

    public Plant(String id, String name, double price, int quantity, String category, String growthStage) {
        super(id, name, price, quantity);
        this.category = category;
        this.growthStage = growthStage;
    }

    @Override
    public String getType() {
        return "Plant";
    }

    @Override
    public String details() {
        return String.format("Plant: %s | Cat: %s | Stage: %s | Price: %.2f | Qty: %d",
                getName(), category, growthStage, getPrice(), getQuantity());
    }

    public String getCategory() {
        return category;
    }
}
