package com.nursery.service;

import com.nursery.model.BaseItem;
import com.nursery.util.FileIOHandler;
import java.util.Date;
import java.util.List;

public class SalesManager {
    private static final String SALES_FILE = "sales_log.txt";

    public boolean processSale(BaseItem item, int quantity, String buyer) {
        if (item.getQuantity() >= quantity) {
            double total = item.getPrice() * quantity;
            item.setQuantity(item.getQuantity() - quantity);

            String record = String.format("%s, %s, %d, %.2f, %s",
                    buyer, item.getName(), quantity, total, new Date().toString());

            FileIOHandler.saveLines(SALES_FILE, List.of(record), true);
            return true;
        }
        return false;
    }
}
