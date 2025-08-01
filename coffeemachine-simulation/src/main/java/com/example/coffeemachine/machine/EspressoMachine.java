package com.example.coffeemachine.machine;

import org.springframework.stereotype.Component;

@Component
public class EspressoMachine implements CoffeeMachine {

    public EspressoMachine() {
        System.out.println("EspressoMachine instantiated");
    }

    @Override
    public void makeCoffee() {
        System.out.println("Making espresso...");
    }
}