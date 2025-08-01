package com.springlearning.restaurant.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private Long id;
    private List<Dish> dishes;
    private String customerName;
    private LocalDateTime orderTime;
    private String status; // PENDING, PREPARING, READY, SERVED

    public Order(Long id, List<Dish> dishes, String customerName) {
        this.id = id;
        this.dishes = dishes;
        this.customerName = customerName;
        this.orderTime = LocalDateTime.now();
        this.status = "PENDING";
    }

    public double getTotalPrice() {
        return dishes.stream().mapToDouble(Dish::getPrice).sum();
    }

    public int getTotalPreparationTime() {
        return dishes.stream().mapToInt(Dish::getPreparationTime).max().orElse(0);
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public List<Dish> getDishes() { return dishes; }
    public void setDishes(List<Dish> dishes) { this.dishes = dishes; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Order #%d for %s - %s ($%.2f)", 
                id, customerName, status, getTotalPrice());
    }
} 