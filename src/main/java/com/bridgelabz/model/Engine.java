package com.bridgelabz.model;

import org.springframework.stereotype.Component;

@Component
public class Engine {
    private int eng_name;

    //constructor
    public Engine(){
        System.out.println("Engine object created");
    }

    //display method
    public void display(){
        System.out.println("Display method of Engine object");
    }
}
