package com.springlearning.restaurant.model;

public class Dish {
    private String name;
    private String cuisine;
    private int preparationTime; // in minutes
    private double price;
    private String difficulty;

    public Dish(String name, String cuisine, int preparationTime, double price, String difficulty) {
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
        this.price = price;
        this.difficulty = difficulty;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public int getPreparationTime() { return preparationTime; }
    public void setPreparationTime(int preparationTime) { this.preparationTime = preparationTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    @Override
    public String toString() {
        return String.format("%s (%s) - $%.2f [%s, %d min]", 
                name, cuisine, price, difficulty, preparationTime);
    }
} 