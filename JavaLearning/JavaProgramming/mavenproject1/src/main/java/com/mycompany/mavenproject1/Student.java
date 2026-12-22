/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public class Student extends Person {
    
    double gpa;
    
    Student(String first, String last, double gpa)  {
        super(first, last);
        this.gpa = gpa;
    }
    
    void showGpa() {
        System.out.println("My gpa: " + gpa);
    }
    
    
}
      