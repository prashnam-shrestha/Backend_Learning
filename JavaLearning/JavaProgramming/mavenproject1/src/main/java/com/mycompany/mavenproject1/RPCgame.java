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

public class RPCgame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // ROCK PAPER SCISSORS
        
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        System.out.print("(1) ROCK   (2) PAPER   (3) SCISSORS:  ");
        int choice = sc.nextInt();
        char playerChoice;
        
        switch(choice) {
            case 1 -> playerChoice = 'R';
            case 2 -> playerChoice = 'P';
            case 3 -> playerChoice = 'S';
            default -> {
                System.out.println("Invalid choice! ");
                return;
            }
        }
        
        int choice2 = random.nextInt(1,4);
        char compChoice;
        switch(choice2) {
            case 1 -> compChoice = 'R';
            case 2 -> compChoice = 'P';
            case 3 -> compChoice = 'S';
            default -> compChoice = 'R';
           
        }

        System.out.printf("Computer picked: %c\n", compChoice);
        
        boolean win = false;
        
        if (compChoice == playerChoice) {
            System.out.println("DECISION: TIE!");
            return;
        }
        
        if (compChoice == 'R' && playerChoice == 'P') {
            win = true;
        }
        else if (compChoice == 'P' && playerChoice == 'S') {
            win = true;
        }
        else if (compChoice == 'S' && playerChoice == 'R') {
            win = true;
        }
        
        if (win) {
            System.out.println("DECISION: WIN!");
        }
        else {
            System.out.println("DECISION: LOSE!");
        }
    }
    
}
