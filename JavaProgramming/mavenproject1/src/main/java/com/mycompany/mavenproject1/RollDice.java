/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */

import java.util.Scanner;
import java.util.Random;
        
public class RollDice {
    

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();
    
    public static void main(String[] args) {
        
        
        boolean running = true;
        while (running) {
            
            System.out.println("\n| Welcome to DiceRoll |");
            
            System.out.print("How many times (0 to QUIT) ?: ");
            int times = sc.nextInt();
            if (times == 0) {
                running = false;
            }
            int total = 0;
            
            for (int i = 0; i < times; i++) {
                
                int dice = random.nextInt(1, 7); 
                displayDice(dice);
                total += dice;
                System.out.printf("You rolled: %d\n", dice);
                
            }
            
            System.out.printf("Your total is: %d\n", total);
        }
        
    }
    
    static void displayDice(int num) {
        System.out.println("\n --------- ");
        
        if (num == 1) {

            System.out.println("|         |");
            System.out.println("|    •    |");
            System.out.println("|         |");
            
        }
        else if (num == 2) {
            System.out.println("|  •      |");
            System.out.println("|         |");
            System.out.println("|      •  |");
        }
        else if (num == 3) {
            System.out.println("|  •      |");
            System.out.println("|    •    |");
            System.out.println("|      •  |");
        }
        else if (num == 4) {
            System.out.println("|  •   •  |");
            System.out.println("|         |");
            System.out.println("|  •   •  |");
        }
        else if (num == 5) {
            System.out.println("|  •   •  |");
            System.out.println("|    •    |");
            System.out.println("|  •   •  |");
        }
        else if (num == 6) {
            System.out.println("|  •   •  |");
            System.out.println("|  •   •  |");
            System.out.println("|  •   •  |");
        }
        
        System.out.println(" --------- ");
    }
    
     
}
