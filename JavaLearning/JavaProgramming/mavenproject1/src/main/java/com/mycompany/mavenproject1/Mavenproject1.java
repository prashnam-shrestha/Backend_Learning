/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */

import java.util.Scanner; 
import java.util.ArrayList;

public class Mavenproject1 {
    
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        
        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Prashnam");
        Friend friend3 = new Friend("Sandy");
        
        System.out.println(friend1.name);
        System.out.println(friend2.name);
        System.out.println(friend3.name);
         
        System.out.println(Friend.numOfFriends); 
        Friend.showFriends();
    }
    

}
