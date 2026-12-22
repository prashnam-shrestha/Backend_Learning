/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public abstract class Shape {
    
    abstract double area(); // ABSTRACT
    
    void display() { // Concrete Method
        System.out.println("This is a shape");
    }
    
}
