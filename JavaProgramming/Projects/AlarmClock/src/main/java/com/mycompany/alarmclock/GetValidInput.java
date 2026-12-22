/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alarmclock;

/**
 *
 * @author prashnamshrestha
 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class GetValidInput {
    
    
    GetValidInput() {
        
    }
    
    int getValidInt(String text, int min, int max) {
        
        Scanner sc = new Scanner(System.in);
        int run = 0;
        while (run < 3) {
            
            try {
                
                System.out.println();
                System.out.print(text);
                int input = sc.nextInt();
                
                if (input < min || input > max) {
                    throw new InputInvalidRange();
                }

                return input;
            }
            catch (InputMismatchException e) {
                System.out.println("Please enter a number!");
            }
            catch (InputInvalidRange e) {
                System.out.printf("Please enter between (%d - %d)\n", min, max);
                
            }
            catch (Exception e) {
                System.out.println("Something went wrong! ");
            }
            sc.nextLine();
            
            run++;
        }
        
        
        return -1;
        
    }
    
    double getValidDouble(String text, double min, double max) {

        Scanner sc = new Scanner(System.in);
        int run = 0;

        while (run < 3) {
            try {
                System.out.print(text);
                double input = sc.nextDouble();

                if (input < min || input > max) {
                    throw new InputInvalidRange();
                }

                return input;
            }
            catch (InputMismatchException e) {
                System.out.println("Please enter a valid decimal number!");
            }
            catch (InputInvalidRange e) {
                System.out.printf("Please enter between (%.2f - %.2f)\n", min, max);
            }

            sc.nextLine();
            run++;
        }

        return -1;
    }
    
    String getValidString(String text) {

        Scanner sc = new Scanner(System.in);
        int run = 0;

        while (run < 3) {
            System.out.print(text);
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
            run++;
        }

        return null;
    }
    
    boolean getValidBoolean(String text) {

        Scanner sc = new Scanner(System.in);
        int run = 0;

        while (run < 3) {
            System.out.print(text);
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("Y")) {
                return true;
            }

            if (input.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N!");
            run++;
        }

        return false;
    }

    char getValidChar(String text) {
        Scanner sc = new Scanner(System.in);
        int run = 0;

        while (run < 3) {
            System.out.print(text);
            String input = sc.nextLine().trim();

            if (input.length() == 1) {
                return input.charAt(0);
            }

            System.out.println("Please enter a single character!");
            run++;
        }
        sc.close();

        return '\0';
    }

    
}
