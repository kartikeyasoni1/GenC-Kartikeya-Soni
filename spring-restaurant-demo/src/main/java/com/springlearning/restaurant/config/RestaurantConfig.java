package com.springlearning.restaurant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Profile;

import java.time.format.DateTimeFormatter;
import java.util.Random;

@Configuration
@EnableAspectJAutoProxy // Enable AOP
public class RestaurantConfig {

    @Bean
    public DateTimeFormatter orderTimeFormatter() {
        return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    @Bean
    public Random randomGenerator() {
        return new Random();
    }

    // Profile-specific beans
    @Bean
    @Profile("development")
    public String developmentMessage() {
        return "🔧 Running in DEVELOPMENT mode - Debug logging enabled";
    }

    @Bean
    @Profile("production")
    public String productionMessage() {
        return "🚀 Running in PRODUCTION mode - Optimized for performance";
    }

    @Bean
    @Profile("test")
    public String testMessage() {
        return "🧪 Running in TEST mode - Test data loaded";
    }
} 