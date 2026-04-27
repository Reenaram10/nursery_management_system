package com.nursery.management.model;

import jakarta.persistence.*;

@Entity
public class Seed {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private Double price;
    private Integer quantity;
    private String description;

    public Seed() {
    }

    public Seed(String name, String category, Double price, Integer quantity, String description) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static SeedBuilder builder() {
        return new SeedBuilder();
    }

    public static class SeedBuilder {
        private String name;
        private String category;
        private Double price;
        private Integer quantity;
        private String description;

        public SeedBuilder name(String name) {
            this.name = name;
            return this;
        }

        public SeedBuilder category(String category) {
            this.category = category;
            return this;
        }

        public SeedBuilder price(Double price) {
            this.price = price;
            return this;
        }

        public SeedBuilder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public SeedBuilder description(String description) {
            this.description = description;
            return this;
        }

        public Seed build() {
            return new Seed(name, category, price, quantity, description);
        }
    }
}
