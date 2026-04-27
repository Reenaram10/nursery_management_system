package com.nursery.management.controller;

import com.nursery.management.model.Seed;
import com.nursery.management.repository.SeedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/seeds")
public class SeedController {
    @Autowired
    private SeedRepository seedRepository;

    @GetMapping
    public List<Seed> getAllSeeds() {
        return seedRepository.findAll();
    }

    @PostMapping
    public Seed saveSeed(@RequestBody Seed seed) {
        return seedRepository.save(seed);
    }

    @DeleteMapping("/{id}")
    public void deleteSeed(@PathVariable Long id) {
        seedRepository.deleteById(id);
    }
}
