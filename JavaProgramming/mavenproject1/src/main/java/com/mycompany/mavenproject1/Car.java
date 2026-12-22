/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public class Car {
   
    private final String model;
    private String color;
    private int price;
    
    Car(String model, String color, int price) {
        this.model = model;
        this.color = color;
        this.price = price;
    }

    // GETTERS AND SETTERS
    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    
    
    
    
    @Override
    public String toString() {
        return model + " " + color + " " + price;
    }
    

}
