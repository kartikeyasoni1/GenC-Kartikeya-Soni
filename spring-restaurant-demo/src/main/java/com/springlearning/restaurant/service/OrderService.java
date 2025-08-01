package com.springlearning.restaurant.service;

import com.springlearning.restaurant.model.Dish;
import com.springlearning.restaurant.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    // Constructor Injection (Recommended)
    private final ChefService chefService;
    
    // Field Injection (for demonstration)
    @Autowired
    private KitchenService kitchenService;

    private final AtomicLong orderCounter = new AtomicLong(1);
    private final List<Order> orders = new ArrayList<>();

    // Constructor Injection
    public OrderService(ChefService chefService) {
        this.chefService = chefService;
        System.out.println("💡 OrderService created with ChefService dependency injected");
    }

    public Order createOrder(String customerName, String... dishNames) {
        List<Dish> orderedDishes = new ArrayList<>();
        List<Dish> menu = chefService.getMenu();
        
        for (String dishName : dishNames) {
            menu.stream()
                .filter(dish -> dish.getName().equalsIgnoreCase(dishName))
                .findFirst()
                .ifPresent(orderedDishes::add);
        }
        
        if (orderedDishes.isEmpty()) {
            // Add random dishes if none specified
            orderedDishes.add(chefService.getRandomDish());
        }
        
        Order order = new Order(orderCounter.getAndIncrement(), orderedDishes, customerName);
        orders.add(order);
        
        System.out.println("📝 New order created: " + order);
        return order;
    }

    public void processOrder(Order order) {
        System.out.println("⚡ Processing order #" + order.getId());
        
        // Check kitchen capacity
        if (kitchenService.hasCapacity()) {
            kitchenService.assignOrder(order);
            chefService.prepareOrder(order);
            order.setStatus("SERVED");
            System.out.println("🎉 Order #" + order.getId() + " has been served to " + order.getCustomerName());
        } else {
            System.out.println("⏰ Kitchen is busy. Order #" + order.getId() + " added to queue");
        }
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public Order getOrderById(Long id) {
        return orders.stream()
            .filter(order -> order.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    // Demonstrating method with multiple dependencies
    public void generateDailyReport() {
        System.out.println("\n📊 Daily Restaurant Report");
        System.out.println("==========================");
        System.out.println("Chef: " + chefService.getChefName());
        System.out.println("Kitchen Status: " + kitchenService.getStatus());
        System.out.println("Total Orders: " + orders.size());
        
        double totalRevenue = orders.stream()
            .mapToDouble(Order::getTotalPrice)
            .sum();
        System.out.println("Total Revenue: $" + String.format("%.2f", totalRevenue));
    }
} 