/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public class Employee extends Person {
    
    int salary;
    
    Employee(String first, String last, int salary) {
        super(first, last);
        this.salary = salary;
    }
     
    void showSalary() {
        System.out.println("My salary: " + salary);
    }
}
