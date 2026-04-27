package com.nursery.management.controller;

import com.nursery.management.model.Plant;
import com.nursery.management.service.PlantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plants")
public class PlantController {
    @Autowired
    private PlantService plantService;

    @GetMapping
    public List<Plant> getAllPlants() {
        return plantService.getAllPlants();
    }

    @GetMapping("/{id}")
    public Plant getPlantById(@PathVariable Long id) {
        return plantService.getPlantById(id);
    }

    @PostMapping
    public Plant savePlant(@RequestBody Plant plant) {
        return plantService.savePlant(plant);
    }

    @DeleteMapping("/{id}")
    public void deletePlant(@PathVariable Long id) {
        plantService.deletePlant(id);
    }

    @GetMapping("/low-stock")
    public List<Plant> getLowStock(@RequestParam(defaultValue = "10") Integer threshold) {
        return plantService.getLowStockPlants(threshold);
    }
}
