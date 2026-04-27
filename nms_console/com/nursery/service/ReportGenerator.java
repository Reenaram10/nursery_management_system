package com.nursery.service;

import com.nursery.util.FileIOHandler;
import java.util.List;

public class ReportGenerator {
    public void generateInventorySummary(InventoryManager im) {
        System.out.println("\n--- Inventory Summary Report ---");
        for (var item : im.getAllItems()) {
            System.out.println(item.details());
        }
    }

    public void generateSalesReport() {
        System.out.println("\n--- Sales History Report ---");
        List<String> sales = FileIOHandler.readLines("sales_log.txt");
        if (sales.isEmpty()) {
            System.out.println("No sales records found.");
        } else {
            for (String s : sales) {
                System.out.println(s);
            }
        }
    }
}
