package com.springlearning.restaurant.service;

import com.springlearning.restaurant.model.Dish;
import com.springlearning.restaurant.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Service
@Scope("singleton") // Demonstrating Bean Scopes
public class ChefService {

    @Value("${restaurant.chef.name:Master Chef}")
    private String chefName;

    @Value("${restaurant.chef.specialty:International}")
    private String specialty;

    private List<Dish> menu;
    private Random random = new Random();

    @PostConstruct // Bean Lifecycle - Initialization
    public void initializeChef() {
        System.out.println("👨‍🍳 Chef " + chefName + " is preparing the kitchen...");
        createMenu();
        System.out.println("📋 Menu created with " + menu.size() + " dishes");
    }

    @PreDestroy // Bean Lifecycle - Destruction
    public void cleanupKitchen() {
        System.out.println("🧹 Chef " + chefName + " is cleaning up the kitchen...");
    }

    private void createMenu() {
        menu = Arrays.asList(
            new Dish("Pasta Carbonara", "Italian", 15, 18.50, "Medium"),
            new Dish("Grilled Salmon", "Mediterranean", 20, 24.99, "Easy"),
            new Dish("Beef Wellington", "British", 45, 35.00, "Hard"),
            new Dish("Chicken Tikka Masala", "Indian", 25, 19.99, "Medium"),
            new Dish("Caesar Salad", "American", 10, 12.50, "Easy"),
            new Dish("Ramen Bowl", "Japanese", 18, 16.99, "Medium")
        );
    }

    public List<Dish> getMenu() {
        return menu;
    }

    public void prepareDish(Dish dish) {
        System.out.println("👨‍🍳 Chef " + chefName + " is preparing: " + dish.getName());
        
        // Simulate cooking time
        try {
            Thread.sleep(dish.getPreparationTime() * 10); // Reduced for demo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ " + dish.getName() + " is ready!");
    }

    public void prepareOrder(Order order) {
        System.out.println("📋 Chef " + chefName + " received order #" + order.getId());
        order.setStatus("PREPARING");
        
        for (Dish dish : order.getDishes()) {
            prepareDish(dish);
        }
        
        order.setStatus("READY");
        System.out.println("🍽️ Order #" + order.getId() + " is ready for serving!");
    }

    public String getChefName() {
        return chefName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Dish getRandomDish() {
        return menu.get(random.nextInt(menu.size()));
    }
} 