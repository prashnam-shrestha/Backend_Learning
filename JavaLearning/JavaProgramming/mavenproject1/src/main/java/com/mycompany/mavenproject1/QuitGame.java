/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */

import java.util.ArrayList;
import java.util.Scanner;

public class QuitGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int totalScore = 0;
        
        ArrayList <String> questions = new ArrayList<>();
        
        questions.add("What is the main function of router?");
        questions.add("What is the brain of the computer?");
        questions.add("What year was Facebook lunched?");
        questions.add("Who is known as father of computer?");
        questions.add("What was the first programming language?");
        

        ArrayList<ArrayList<String>> options = new ArrayList<>();

        options.add(new ArrayList<>());
        options.add(new ArrayList<>());
        options.add(new ArrayList<>());
        options.add(new ArrayList<>());
        options.add(new ArrayList<>());

        // Question 1
        options.get(0).add("1. Storing files");
        options.get(0).add("2. Encrypting data");
        options.get(0).add("3. Directing internet");
        options.get(0).add("4. Processing data");

        // Question 2
        options.get(1).add("1. CPU");
        options.get(1).add("2. RAM");
        options.get(1).add("3. Hard Drive");
        options.get(1).add("4. GPU");

        // Question 3
        options.get(2).add("1. 2000");
        options.get(2).add("2. 2004");
        options.get(2).add("3. 2006");
        options.get(2).add("4. 2008");

        // Question 4
        options.get(3).add("1. Alan Turing");
        options.get(3).add("2. Charles Babbage");
        options.get(3).add("3. Bill Gates");
        options.get(3).add("4. Steve Jobs");

        // Question 5
        options.get(4).add("1. Python");
        options.get(4).add("2. FORTRAN");
        options.get(4).add("3. Assembly");
        options.get(4).add("4. Plankalkül");
        
        ArrayList <Integer> answers = new ArrayList<>();
        answers.add(3);
        answers.add(1);
        answers.add(2);
        answers.add(2);
        answers.add(2);
        
        int size = questions.size();
        
        for (int i = 0; i < size; i++) {
            
            System.out.println(questions.get(i));
            
            for (String option: options.get(i)) {
                
                System.out.println(option);
            }
            
            System.out.print("Answer: ");
            int ans = sc.nextInt();
            sc.nextLine();
            
            if (answers.get(i) == ans) {
                totalScore ++;
            }
            
            
            
        }
        
        System.out.printf("You got %d out of %d", totalScore, questions.size());
        
        
    }
    
}
