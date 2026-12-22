/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public class Friend {
    
    static int numOfFriends;
    String name;
    
    Friend(String name) {
        this.name = name;
        numOfFriends++;
    }
    
    static void showFriends() {
        System.out.printf("You have %d\n", numOfFriends);
    }
}
