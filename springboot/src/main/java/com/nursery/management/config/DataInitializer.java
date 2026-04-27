package com.nursery.management.config;

import com.nursery.management.model.Plant;
import com.nursery.management.model.Seed;
import com.nursery.management.model.Tool;
import com.nursery.management.repository.PlantRepository;
import com.nursery.management.repository.SeedRepository;
import com.nursery.management.repository.ToolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private PlantRepository plantRepository;

    @Autowired
    private ToolRepository toolRepository;

    @Autowired
    private SeedRepository seedRepository;

    @Override
    public void run(String... args) throws Exception {
        if (plantRepository.count() == 0) {
            plantRepository.saveAll(List.of(
                new Plant("Monstera Deliciosa", "Indoor", 25.00, 14, "Mature"),
                new Plant("Snake Plant", "Indoor", 12.00, 4, "Vegetative"),
                new Plant("Lavender", "Outdoor", 8.50, 50, "Flowering"),
                new Plant("Fiddle Leaf Fig", "Indoor", 35.00, 10, "Mature"),
                new Plant("Aloe Vera", "Succulent", 6.50, 25, "Vegetative"),
                new Plant("Peace Lily", "Indoor", 15.00, 8, "Flowering"),
                new Plant("Spider Plant", "Indoor", 9.00, 30, "Vegetative"),
                new Plant("Rose Bush", "Outdoor", 20.00, 12, "Flowering"),
                new Plant("Basil", "Herb", 4.50, 40, "Seedling"),
                new Plant("Mint", "Herb", 4.00, 35, "Vegetative"),
                new Plant("Pothos", "Indoor", 11.00, 20, "Mature"),
                new Plant("ZZ Plant", "Indoor", 18.00, 15, "Vegetative"),
                new Plant("Bonsai Tree", "Indoor", 45.00, 5, "Mature"),
                new Plant("Orchid", "Indoor", 22.00, 6, "Flowering"),
                new Plant("Cactus", "Succulent", 7.00, 45, "Mature"),
                new Plant("Tomato Plant", "Vegetable", 5.50, 20, "Seedling"),
                new Plant("Marigold", "Outdoor", 3.50, 60, "Flowering"),
                new Plant("Fern", "Indoor", 14.00, 18, "Vegetative"),
                new Plant("English Ivy", "Indoor", 10.00, 22, "Vegetative"),
                new Plant("Sunflower", "Outdoor", 6.00, 30, "Seedling")
            ));
        }

        if (toolRepository.count() == 0) {
            toolRepository.saveAll(List.of(
                new Tool("Hand Trowel", "Hand Tool", 8.99, 50, "Basic trowel for digging small holes."),
                new Tool("Pruning Shears", "Cutting", 15.50, 30, "Sharp shears for trimming plants."),
                new Tool("Watering Can", "Watering", 12.00, 20, "2-gallon classic watering can."),
                new Tool("Garden Hoe", "Long Handle", 22.00, 15, "Sturdy hoe for weeding."),
                new Tool("Rake", "Long Handle", 18.50, 25, "Standard leaf rake."),
                new Tool("Spade", "Long Handle", 25.00, 10, "Heavy-duty digging spade."),
                new Tool("Garden Gloves", "Apparel", 6.99, 100, "Protective gardening gloves."),
                new Tool("Wheelbarrow", "Transport", 85.00, 5, "Large capacity metal wheelbarrow."),
                new Tool("Hori Hori Knife", "Hand Tool", 20.00, 12, "Japanese gardening knife."),
                new Tool("Loppers", "Cutting", 35.00, 8, "Long-handled loppers for thick branches."),
                new Tool("Garden Hose", "Watering", 28.00, 40, "50ft flexible garden hose."),
                new Tool("Sprayer", "Watering", 14.00, 22, "Pump action pesticide/water sprayer."),
                new Tool("Weeder", "Hand Tool", 7.50, 35, "Hand-held dandelion weeder."),
                new Tool("Soil Tester", "Accessory", 16.00, 18, "Tests pH and moisture levels."),
                new Tool("Kneeling Pad", "Accessory", 9.50, 45, "Foam pad for comfortable kneeling."),
                new Tool("Hedge Shears", "Cutting", 24.00, 15, "Manual hedge trimmers."),
                new Tool("Cultivator", "Hand Tool", 11.00, 28, "3-prong hand cultivator."),
                new Tool("Pitchfork", "Long Handle", 26.00, 10, "Sturdy pitchfork for compost."),
                new Tool("Plant Ties", "Accessory", 3.99, 150, "Soft ties for supporting plants."),
                new Tool("Grafting Tape", "Accessory", 5.50, 60, "Self-adhesive grafting tape.")
            ));
        }

        if (seedRepository.count() == 0) {
            seedRepository.saveAll(List.of(
                new Seed("Tomato Seeds", "Vegetable", 2.99, 100, "Delicious red beefsteak tomatoes."),
                new Seed("Carrot Seeds", "Vegetable", 1.99, 150, "Sweet and crunchy orange carrots."),
                new Seed("Sunflower Seeds", "Flower", 3.50, 80, "Giant yellow sunflowers."),
                new Seed("Basil Seeds", "Herb", 2.50, 120, "Aromatic Genovese basil."),
                new Seed("Pumpkin Seeds", "Vegetable", 4.00, 50, "Large Halloween pumpkins."),
                new Seed("Lettuce Seeds", "Vegetable", 2.00, 200, "Crisp iceberg lettuce."),
                new Seed("Radish Seeds", "Vegetable", 1.50, 180, "Fast-growing red radishes."),
                new Seed("Pepper Seeds", "Vegetable", 3.20, 60, "Spicy jalapeño peppers."),
                new Seed("Cucumber Seeds", "Vegetable", 2.80, 90, "Crisp pickling cucumbers."),
                new Seed("Zucchini Seeds", "Vegetable", 3.00, 75, "Prolific green zucchini."),
                new Seed("Lavender Seeds", "Herb", 4.50, 40, "Fragrant English lavender."),
                new Seed("Marigold Seeds", "Flower", 2.20, 110, "Bright orange pest-repellent flowers."),
                new Seed("Cilantro Seeds", "Herb", 2.00, 130, "Fresh cilantro/coriander."),
                new Seed("Parsley Seeds", "Herb", 1.80, 140, "Curly leaf parsley."),
                new Seed("Watermelon Seeds", "Fruit", 3.80, 45, "Sweet Crimson Sweet watermelon."),
                new Seed("Strawberry Seeds", "Fruit", 4.50, 30, "Everbearing sweet strawberries."),
                new Seed("Daisy Seeds", "Flower", 2.50, 100, "Classic white daisies."),
                new Seed("Mint Seeds", "Herb", 2.60, 90, "Vigorous peppermint."),
                new Seed("Spinach Seeds", "Vegetable", 2.30, 160, "Iron-rich spinach leaves."),
                new Seed("Pea Seeds", "Vegetable", 2.40, 85, "Sweet sugar snap peas.")
            ));
        }
        
    }
}
