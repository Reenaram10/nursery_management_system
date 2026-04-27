package com.nursery.management.controller;

import com.nursery.management.model.Sale;
import com.nursery.management.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {
    @Autowired
    private SaleService saleService;

    @GetMapping
    public List<Sale> getAllSales() {
        return saleService.getAllSales();
    }

    @PostMapping
    public Sale recordSale(@RequestBody Sale sale) {
        return saleService.recordSale(sale);
    }

    @GetMapping("/revenue")
    public Double getRevenue() {
        return saleService.getTotalRevenue();
    }
}
