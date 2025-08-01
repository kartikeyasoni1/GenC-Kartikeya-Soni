package com.example.coffeemachine.service;

import com.example.coffeemachine.machine.CoffeeMachine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Service
public class CafeService {

    private final CoffeeMachine coffeeMachine;

    @Autowired
    public CafeService(@Qualifier("espressoMachine") CoffeeMachine coffeeMachine) {
        this.coffeeMachine = coffeeMachine;
    }

    @PostConstruct
    public void init() {
        System.out.println("CafeService is initialized.");
    }

    public void serveCoffee() {
        coffeeMachine.makeCoffee();
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("CafeService is being destroyed.");
    }
}