package com.nursery.management.model;

import jakarta.persistence.*;

@Entity
public class Plant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private Double price;
    private Integer quantity;
    private String growthStage;

    public Plant() {
    }

    public Plant(String name, String category, Double price, Integer quantity, String growthStage) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.growthStage = growthStage;
    }

    public static PlantBuilder builder() {
        return new PlantBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getGrowthStage() {
        return growthStage;
    }

    public void setGrowthStage(String growthStage) {
        this.growthStage = growthStage;
    }

    public static class PlantBuilder {
        private String name;
        private String category;
        private Double price;
        private Integer quantity;
        private String growthStage;

        public PlantBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PlantBuilder category(String category) {
            this.category = category;
            return this;
        }

        public PlantBuilder price(Double price) {
            this.price = price;
            return this;
        }

        public PlantBuilder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public PlantBuilder growthStage(String growthStage) {
            this.growthStage = growthStage;
            return this;
        }

        public Plant build() {
            return new Plant(name, category, price, quantity, growthStage);
        }
    }
}
