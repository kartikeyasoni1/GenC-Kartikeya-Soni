package com.springlearning.restaurant;

import com.springlearning.restaurant.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class RestaurantApplication implements CommandLineRunner {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private ApplicationContext applicationContext;

    public static void main(String[] args) {
        System.out.println("🍽️  Starting Spring Restaurant Demo");
        System.out.println("=====================================");
        SpringApplication.run(RestaurantApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n🎯 Demonstrating Spring Core Concepts:");
        System.out.println("======================================");
        
        // Demonstrate the restaurant operations
        restaurantService.simulateRestaurantDay();
        
        // Show bean information
        showBeanInformation();
    }

    private void showBeanInformation() {
        System.out.println("\n📋 Spring Container Information:");
        System.out.println("=================================");
        System.out.println("Total beans in context: " + applicationContext.getBeanDefinitionCount());
        
        // Show some key beans we created
        String[] ourBeans = {"chefService", "orderService", "kitchenService", "restaurantService"};
        for (String beanName : ourBeans) {
            if (applicationContext.containsBean(beanName)) {
                Object bean = applicationContext.getBean(beanName);
                System.out.println("✅ " + beanName + " -> " + bean.getClass().getSimpleName());
            }
        }
    }
} 