package com.nursery.management.service;

import com.nursery.management.model.Sale;
import com.nursery.management.model.Plant;
import com.nursery.management.model.Tool;
import com.nursery.management.model.Seed;
import com.nursery.management.repository.SaleRepository;
import com.nursery.management.repository.PlantRepository;
import com.nursery.management.repository.ToolRepository;
import com.nursery.management.repository.SeedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SaleService {
    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private PlantRepository plantRepository;

    @Autowired
    private ToolRepository toolRepository;

    @Autowired
    private SeedRepository seedRepository;

    @Transactional
    public Sale recordSale(Sale sale) {
        if (sale.getPlant() != null && sale.getPlant().getId() != null) {
            Plant plant = plantRepository.findById(sale.getPlant().getId())
                    .orElseThrow(() -> new RuntimeException("Plant not found"));
            if (plant.getQuantity() < sale.getQuantity()) {
                throw new RuntimeException("Insufficient plant stock");
            }
            plant.setQuantity(plant.getQuantity() - sale.getQuantity());
            plantRepository.save(plant);
            sale.setPlant(plant);
            sale.setTotalPrice(plant.getPrice() * sale.getQuantity());
        } else if (sale.getTool() != null && sale.getTool().getId() != null) {
            Tool tool = toolRepository.findById(sale.getTool().getId())
                    .orElseThrow(() -> new RuntimeException("Tool not found"));
            if (tool.getQuantity() < sale.getQuantity()) {
                throw new RuntimeException("Insufficient tool stock");
            }
            tool.setQuantity(tool.getQuantity() - sale.getQuantity());
            toolRepository.save(tool);
            sale.setTool(tool);
            sale.setTotalPrice(tool.getPrice() * sale.getQuantity());
        } else if (sale.getSeed() != null && sale.getSeed().getId() != null) {
            Seed seed = seedRepository.findById(sale.getSeed().getId())
                    .orElseThrow(() -> new RuntimeException("Seed not found"));
            if (seed.getQuantity() < sale.getQuantity()) {
                throw new RuntimeException("Insufficient seed stock");
            }
            seed.setQuantity(seed.getQuantity() - sale.getQuantity());
            seedRepository.save(seed);
            sale.setSeed(seed);
            sale.setTotalPrice(seed.getPrice() * sale.getQuantity());
        } else {
            throw new RuntimeException("Neither Plant, Tool nor Seed specified for sale");
        }

        sale.setSaleDate(LocalDateTime.now());
        return saleRepository.save(sale);
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Double getTotalRevenue() {
        return saleRepository.findAll().stream()
                .mapToDouble(Sale::getTotalPrice)
                .sum();
    }

    public List<Sale> getSalesInPeriod(LocalDateTime start, LocalDateTime end) {
        return saleRepository.findBySaleDateBetween(start, end);
    }
}
