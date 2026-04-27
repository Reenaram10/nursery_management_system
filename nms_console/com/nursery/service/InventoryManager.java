package com.nursery.service;

import com.nursery.model.*;
import com.nursery.util.FileIOHandler;
import java.util.*;

public class InventoryManager {
    private static final String DATA_FILE = "inventory.txt";
    private List<BaseItem> items = new ArrayList<>();

    public InventoryManager() {
        loadInventory();
    }

    public void addItem(BaseItem item) {
        items.add(item);
        saveInventory();
    }

    public void removeItem(String id) {
        items.removeIf(i -> i.getId().equals(id));
        saveInventory();
    }

    public List<BaseItem> getAllItems() {
        return items;
    }

    private void saveInventory() {
        List<String> lines = new ArrayList<>();
        for (BaseItem item : items) {
            if (item instanceof Plant) {
                Plant p = (Plant) item;
                lines.add(String.format("PLANT,%s,%s,%.2f,%d,%s,%s",
                        p.getId(), p.getName(), p.getPrice(), p.getQuantity(), p.getCategory(), "Seedling"));
            } else if (item instanceof GardenTool) {
                GardenTool t = (GardenTool) item;
                lines.add(String.format("TOOL,%s,%s,%.2f,%d,%s,%s",
                        t.getId(), t.getName(), t.getPrice(), t.getQuantity(), "Steel", "Manual"));
            }
        }
        FileIOHandler.saveLines(DATA_FILE, lines, false);
    }

    private void loadInventory() {
        List<String> lines = FileIOHandler.readLines(DATA_FILE);
        for (String line : lines) {
            String[] p = line.split(",");
            if (p[0].equals("PLANT")) {
                items.add(new Plant(p[1], p[2], Double.parseDouble(p[3]), Integer.parseInt(p[4]), p[5], p[6]));
            } else if (p[0].equals("TOOL")) {
                items.add(new GardenTool(p[1], p[2], Double.parseDouble(p[3]), Integer.parseInt(p[4]), p[5], p[6]));
            }
        }
    }
}
