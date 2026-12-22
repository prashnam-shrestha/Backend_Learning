/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public class User {
    
    String userName;
    String email;
    int age;
    
    User(String userName) {
        
        this.userName = userName;
        this.email = "Not provided";
        this.age = 0;
    }
    
    User(String userName, String email) {
        this.userName = userName;
        this.email = email;
    }
    
    User(String userName, String email, int age) {
        this.userName = userName;
        this.email = email;
        this.age = age;
    }
            
}
