
package com.mycompany.mavenproject1;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

public class slotMachine {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        boolean run = true;

        while (run) {
            displayMainMenu();
            int choice = getValidInt(1, 2, "Enter choice");

            switch (choice) {
                case 1 -> {
                    double balance = getValidInt(0, 1000000, "Deposit Balance");
                    playGame(balance);
                }
                case 2 -> run = false;
            }
        }

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║       THANK YOU FOR PLAYING!         ║");
        System.out.println("║          SEE YOU AGAIN! 👋           ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    static void displayMainMenu() {

        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║                                      ║");
        System.out.println("║          🎰  LUCKY SLOTS  🎰          ║");
        System.out.println("║                                      ║");
        System.out.println("║       WELCOME TO THE CASINO!         ║");
        System.out.println("║                                      ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║                                      ║");
        System.out.println("║       [1]  PLAY SLOT MACHINE         ║");
        System.out.println("║       [2]  EXIT GAME                 ║");
        System.out.println("║                                      ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();
    }

    static void displaySlotMachine(ArrayList<String> fruits) {

        System.out.println("\n");
        System.out.println("       ╔═══════════════════════╗");
        System.out.println("       ║       🎰 SLOTS 🎰      ║");
        System.out.println("       ╠═══════════════════════╣");
        System.out.println("       ║                       ║");
        System.out.print("       ║     ");

        for (String i : fruits) {
            System.out.print("│ " + i + " ");
        }

        System.out.println("│     ║");
        System.out.println("       ║                       ║");
        System.out.println("       ╚═══════════════════════╝");
        System.out.println();
    }

    static int getValidInt(int start, int end, String request) {

        while (true) {

            System.out.printf("  ➤ %s (%d - %d): ", request, start, end);

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice >= start && choice <= end) {
                return choice;
            }

            System.out.println("  ⚠ Invalid choice! Please try again.");
        }
    }

    static void playGame(double balance) {

        ArrayList<String> fruits = new ArrayList<>();

        while (true) {

            System.out.println("\n");
            System.out.println("  ════════════════════════════════════");
            System.out.printf("       💰 YOUR BALANCE: Rs. %.2f%n", balance);
            System.out.println("  ════════════════════════════════════");
            System.out.println();
            System.out.println("       [1]  SPIN THE REELS");
            System.out.println("       [0]  RETURN TO MAIN MENU");
            System.out.println();

            int choice = getValidInt(0, 1, "Your choice");
            double bet;

            if (choice == 1) {

                System.out.println("\n  ─────────── PLACE YOUR BET ───────────");

                bet = getValidInt(0, (int) balance, "Bet amount (Rs.)");

                fruits.clear();

                // Add Random Fruits
                for (int i = 0; i < 3; i++) {
                    int fruit = random.nextInt(1, 6);

                    switch (fruit) {
                        case 1 -> fruits.add("🍎");
                        case 2 -> fruits.add("🍑");
                        case 3 -> fruits.add("🍇");
                        case 4 -> fruits.add("🥥");
                        case 5 -> fruits.add("🍒");
                    }
                }

                // Display Fruits
                System.out.println("\n       🎲 SPINNING THE REELS...");
                displaySlotMachine(fruits);

                // Get Matches Score
                int score = 0;
                int size = fruits.size();
                Collections.sort(fruits);

                for (int i = 0; i < size - 1; i++) {
                    if (fruits.get(i).equals(fruits.get(i + 1))) {
                        score++;
                    }
                }

                // Calculate Price
                double price = (bet * score) * 0.5;
                balance += price;

                System.out.println("  ════════════════════════════════════");

                if (price == 0) {
                    System.out.println("          ❌  NO WIN THIS TIME!");
                    System.out.printf("          You lost: Rs. %.2f%n", bet);
                    balance -= bet;
                } else {
                    System.out.println("          🎉  CONGRATULATIONS!");
                    System.out.printf("          You won: Rs. %.2f%n", price);
                }

                System.out.println("  ════════════════════════════════════");
                System.out.printf("       💰 REMAINING BALANCE: Rs. %.2f%n", balance);
                System.out.println("  ════════════════════════════════════");

            } else {
                return;
            }
        }
    }
}
