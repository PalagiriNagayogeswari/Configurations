package com.bridgelabz.model;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.bridgelabz.model")
public class AppConfig {
    @Bean
    public Engine engine(){
        return new Engine();
    }

    @Bean
    public Vehicle vehicle(){
        Vehicle vehicle=new Vehicle(engine());
        vehicle.setVehicleName("Hero Honda");
        return vehicle;
    }
}
