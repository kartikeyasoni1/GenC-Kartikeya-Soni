package com.springlearning.restaurant.service;

import com.springlearning.restaurant.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class RestaurantService {

    // Demonstrating different types of Dependency Injection
    
    // Constructor Injection (Recommended)
    private final OrderService orderService;
    private final ChefService chefService;
    
    // Field Injection
    @Autowired
    private KitchenService kitchenService;

    // Constructor with multiple dependencies (IoC in action)
    public RestaurantService(OrderService orderService, ChefService chefService) {
        this.orderService = orderService;
        this.chefService = chefService;
        System.out.println("🏢 RestaurantService initialized with all dependencies");
    }

    public void simulateRestaurantDay() {
        System.out.println("\n🌅 Restaurant Day Simulation Starting...");
        System.out.println("==========================================");
        
        // Show menu
        displayMenu();
        
        // Create sample orders
        createSampleOrders();
        
        // Process orders
        processAllOrders();
        
        // Generate report
        orderService.generateDailyReport();
        
        System.out.println("\n🌙 Restaurant day simulation completed!");
    }

    private void displayMenu() {
        System.out.println("\n📋 Today's Menu by Chef " + chefService.getChefName());
        System.out.println("===============================================");
        chefService.getMenu().forEach(dish -> 
            System.out.println("🍽️ " + dish));
    }

    private void createSampleOrders() {
        System.out.println("\n📝 Creating Sample Orders...");
        System.out.println("============================");
        
        // Create various orders to demonstrate the system
        List<String[]> customerOrders = Arrays.asList(
            new String[]{"Alice", "Pasta Carbonara", "Caesar Salad"},
            new String[]{"Bob", "Grilled Salmon"},
            new String[]{"Charlie", "Beef Wellington", "Ramen Bowl"},
            new String[]{"Diana", "Chicken Tikka Masala"}
        );
        
        for (String[] orderData : customerOrders) {
            String customer = orderData[0];
            String[] dishes = Arrays.copyOfRange(orderData, 1, orderData.length);
            orderService.createOrder(customer, dishes);
        }
    }

    private void processAllOrders() {
        System.out.println("\n⚡ Processing All Orders...");
        System.out.println("===========================");
        
        List<Order> orders = orderService.getAllOrders();
        for (Order order : orders) {
            orderService.processOrder(order);
            System.out.println(); // Add spacing between orders
        }
    }

    // Demonstrating Loose Coupling - we can change implementations without changing this class
    public void getRestaurantStatus() {
        System.out.println("\n📊 Current Restaurant Status:");
        System.out.println("=============================");
        System.out.println("Chef: " + chefService.getChefName() + " (" + chefService.getSpecialty() + ")");
        System.out.println("Kitchen: " + kitchenService.getStatus());
        System.out.println("Total Orders: " + orderService.getAllOrders().size());
    }

    // Method to demonstrate manual order creation
    public Order createCustomOrder(String customerName, String... dishNames) {
        return orderService.createOrder(customerName, dishNames);
    }

    public void processOrder(Long orderId) {
        Order order = orderService.getOrderById(orderId);
        if (order != null) {
            orderService.processOrder(order);
        } else {
            System.out.println("❌ Order not found: " + orderId);
        }
    }
} 