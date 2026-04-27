package com.nursery.management.service;

import com.nursery.management.model.Plant;
import com.nursery.management.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlantService {
    @Autowired
    private PlantRepository plantRepository;

    public List<Plant> getAllPlants() {
        return plantRepository.findAll();
    }

    public Plant getPlantById(Long id) {
        return plantRepository.findById(id).orElse(null);
    }

    public Plant savePlant(Plant plant) {
        return plantRepository.save(plant);
    }

    public void deletePlant(Long id) {
        plantRepository.deleteById(id);
    }

    public List<Plant> getLowStockPlants(Integer threshold) {
        return plantRepository.findByQuantityLessThan(threshold);
    }

    public List<String> getCategories() {
        return plantRepository.findDistinctCategory();
    }
}
