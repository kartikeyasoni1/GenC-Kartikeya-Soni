package com.springlearning.restaurant.service;

import com.springlearning.restaurant.model.Order;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
@Scope("singleton") // Singleton scope - one instance per container
public class KitchenService {

    private final List<Order> activeOrders = new ArrayList<>();
    private final int maxCapacity = 3; // Maximum concurrent orders
    private String status = "READY";

    @PostConstruct
    public void initializeKitchen() {
        System.out.println("🔥 Kitchen service initialized - Ready for orders!");
    }

    public boolean hasCapacity() {
        return activeOrders.size() < maxCapacity;
    }

    public void assignOrder(Order order) {
        if (hasCapacity()) {
            activeOrders.add(order);
            updateStatus();
            System.out.println("🍳 Order #" + order.getId() + " assigned to kitchen");
        }
    }

    public void completeOrder(Order order) {
        activeOrders.remove(order);
        updateStatus();
        System.out.println("✅ Order #" + order.getId() + " completed");
    }

    private void updateStatus() {
        if (activeOrders.isEmpty()) {
            status = "READY";
        } else if (activeOrders.size() >= maxCapacity) {
            status = "BUSY";
        } else {
            status = "ACTIVE";
        }
    }

    public String getStatus() {
        return status + " (" + activeOrders.size() + "/" + maxCapacity + ")";
    }

    public List<Order> getActiveOrders() {
        return new ArrayList<>(activeOrders);
    }

    public int getCapacity() {
        return maxCapacity;
    }

    public int getCurrentLoad() {
        return activeOrders.size();
    }
} 