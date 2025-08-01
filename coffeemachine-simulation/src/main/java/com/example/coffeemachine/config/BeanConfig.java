package com.example.coffeemachine.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.coffeemachine.machine.EspressoMachine;
import com.example.coffeemachine.machine.LatteMachine;

@Configuration
public class BeanConfig {

    @Bean
    public EspressoMachine espressoMachine() {
        return new EspressoMachine();
    }

    @Bean
    public LatteMachine latteMachine() {
        return new LatteMachine();
    }
}