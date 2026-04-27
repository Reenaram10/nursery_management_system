package com.nursery.management.model;

import jakarta.persistence.*;

@Entity
public class Tool {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private Double price;
    private Integer quantity;
    private String description;

    public Tool() {
    }

    public Tool(String name, String category, Double price, Integer quantity, String description) {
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

    public static ToolBuilder builder() {
        return new ToolBuilder();
    }

    public static class ToolBuilder {
        private String name;
        private String category;
        private Double price;
        private Integer quantity;
        private String description;

        public ToolBuilder name(String name) {
            this.name = name;
            return this;
        }

        public ToolBuilder category(String category) {
            this.category = category;
            return this;
        }

        public ToolBuilder price(Double price) {
            this.price = price;
            return this;
        }

        public ToolBuilder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public ToolBuilder description(String description) {
            this.description = description;
            return this;
        }

        public Tool build() {
            return new Tool(name, category, price, quantity, description);
        }
    }
}
