package com.nursery.model;

public class GardenTool extends BaseItem {
    private String material;
    private String toolType;

    public GardenTool(String id, String name, double price, int quantity, String material, String toolType) {
        super(id, name, price, quantity);
        this.material = material;
        this.toolType = toolType;
    }

    @Override
    public String getType() {
        return "Tool";
    }

    @Override
    public String details() {
        return String.format("Tool: %s | Type: %s | Material: %s | Price: %.2f | Qty: %d",
                getName(), toolType, material, getPrice(), getQuantity());
    }
}
