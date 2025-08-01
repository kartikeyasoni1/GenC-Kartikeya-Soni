package com.example.coffeemachine.machine;

import org.springframework.stereotype.Component;

@Component
public class LatteMachine implements CoffeeMachine {

    public LatteMachine() {
        System.out.println("LatteMachine instantiated");
    }

    @Override
    public void makeCoffee() {
        System.out.println("Making a latte...");
    }
}