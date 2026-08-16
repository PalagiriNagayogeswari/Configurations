package com.bridgelabz.model;

import org.springframework.stereotype.Component;

@Component
public class Vehicle {
    private Engine engine;
    private String vehicle_name;

    //constructor injection
    public Vehicle(Engine engine){
        this.engine=engine;
    }

//    setter injection
    public void setVehicleName(String name){
        this.vehicle_name=name;
    }

    public void display(){
        engine.display();
        System.out.println(vehicle_name);
        System.out.println("Display method of Vehicle object");
    }

}
