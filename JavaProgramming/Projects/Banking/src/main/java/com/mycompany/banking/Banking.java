/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.banking;

/**
 *
 * @author prashnamshrestha
 */
import java.util.*;

public class Banking {

    public static void main(String[] args) {

        Data data = new Data();

        boolean runApp = true;
        while (runApp) {

            displayMainMenu();
            int choiceMainMenu = getValidInt(1, 3, "Enter choice: ");

            switch (choiceMainMenu) {

                case 1 -> {
                    if (createAccountOperation(data)) {
                        Account account = data.accounts.get(data.accounts.size() - 1);
                        System.out.printf("""

                                --------------------------------------------------
                                                ACCOUNT CREATED
                                --------------------------------------------------
                                  Account Holder : %s
                                  Account Number : %d
                                  Balance        : $%,.2f
                                --------------------------------------------------

                                """, account.accountOwner.name, account.accountNum, account.accountBal);
                    }
                }
                    
                case 2 -> loginOperation(data);
                case 3 -> runApp = false;

            }
        }
    }

    static Scanner sc = new Scanner(System.in);

    static boolean createAccount(User user, Data data) {
        // CREATE ACCOUNT NOW
        int pin = getValidInt(1000, 9999, "Create 4-digit PIN: ");

        Account account = new Account(user, pin, 0);

        double initialDeposit = getValidInt(1, 100000000, "Initial Deposit: $");
        if (!account.deposit(initialDeposit, true)) {
            return false;
        }
        user.Accounts.add(account);
        data.accounts.add(account);
        return true;
    }

    static boolean createAccountOperation(Data data) {

        System.out.print("Do you have a User Profile? (y/n): ");
        String choice = sc.nextLine().toLowerCase().trim();

        if (choice.equals("y")) {

            // Existing user
            int userID = getValidInt(1, 999999999, "Enter User ID: ");

            for (User user : data.users) {
                if (user.userID == userID) {
                    return createAccount(user, data);
                }
            }
            System.out.println("\nUser profile not found. Please try again.\n");
            return false;

        } else if (choice.equals("n")) {
            // New user
            System.out.print("Enter Full Name: ");
            String name = sc.nextLine();

            int userID = getValidInt(1, 999999999, "Create User ID: ");

            boolean valid = true;
            for (User user : data.users) {
                if (user.userID == userID) {
                    System.out.println("\nThat User ID is already taken. Please choose another.\n");
                    valid = false;
                }
            }
            if (!valid) {
                return false;
            }

            User user = new User(name, userID);

            if (createAccount(user, data)) {
                data.users.add(user);
                return true;
            }
            return false;

        } else {
            System.out.println("\nInvalid choice. Please enter 'y' or 'n'.\n");
            return false;
        }

    }

    static boolean loginOperation(Data data) {
        // Existing user
        int accountNum = getValidInt(1, 999999999, "Enter Account Number: ");
        int pin = getValidInt(1000, 9999, "Enter Account PIN: ");

        for (Account account : data.accounts) {
            if (account.accountNum == accountNum && account.accountPin == pin) {
                return loggedInOperation(account, data);
            }
        }
        System.out.println("\nInvalid account number or PIN. Please try again.\n");
        return false;

    }

    static boolean loggedInOperation(Account account, Data data) {

        boolean runningLoggedInOperation = true;

        while (runningLoggedInOperation) {
            displayAccountMenu();
            int choiceAccountMenu = getValidInt(1, 7, "Enter choice: ");
            switch (choiceAccountMenu) {
                case 1 -> displayBalance(account);
                case 2 -> {
                    System.out.println("""

                            ==================================================
                                             DEPOSIT MONEY
                            ==================================================
                            """);
                    double depositAmount = getValidInt(1, 100000000, "Enter Deposit Amount: $");

                    if (account.deposit(depositAmount, true)) {
                        System.out.printf("""

                                --------------------------------------------------
                                              DEPOSIT SUCCESSFUL
                                --------------------------------------------------
                                Previous Balance : $%.2f
                                Amount Deposited : $%.2f
                                New Balance      : $%.2f
                                --------------------------------------------------

                                """, account.accountBal - depositAmount, depositAmount, account.accountBal);
                    } else {
                        System.out.println("\nDeposit could not be completed. Please try again.\n");
                    }
                }

                case 3 -> {
                    System.out.println("""

                            ==================================================
                                            WITHDRAW MONEY
                            ==================================================
                            """);
                    double withdrawAmount = getValidInt(1, 100000000, "Enter Withdrawal Amount: $");

                    if (account.withdraw(withdrawAmount, true)) {
                        System.out.printf("""

                                --------------------------------------------------
                                             WITHDRAWAL SUCCESSFUL
                                --------------------------------------------------
                                Previous Balance : $%.2f
                                Amount Withdrawn : $%.2f
                                New Balance      : $%.2f
                                --------------------------------------------------

                                """, account.accountBal + withdrawAmount, withdrawAmount, account.accountBal);
                    } else {
                        System.out.println("\nWithdrawal could not be completed. Please check your balance and try again.\n");
                    }
                }

                case 4 -> {
                    System.out.println("""

                            ==================================================
                                             TRANSFER MONEY
                            ==================================================
                            """);

                    int recipientAccNum = getValidInt(1, 999999999, "Enter Recipient Account Number: ");

                    boolean found = false;
                    for (Account i : data.accounts) {
                        if (recipientAccNum == i.accountNum) {
                            found = true;
                            double transferAmount = getValidInt(1, 100000000, "Enter Transfer Amount: $");
                            if (account.transfer(i, transferAmount)) {
                                System.out.printf("""

                                        --------------------------------------------------
                                                       TRANSFER SUCCESSFUL
                                        --------------------------------------------------
                                        Recipient        : %s
                                        Amount           : $%.2f
                                        Previous Balance : $%.2f
                                        New Balance      : $%.2f
                                        --------------------------------------------------

                                        """, i.accountOwner.name, transferAmount, account.accountBal + transferAmount, account.accountBal);
                            } else {
                                System.out.println("\nTransfer could not be completed. Please try again.\n");

                            }
                            break;

                        }
                    }
                    if (!found) {
                        System.out.println("\nRecipient account not found. Please verify the account number.\n");
                    }

                }

                case 5 -> displayTransactionHistory(account);

                case 6 -> displayAccountDetail(account);

                case 7 -> runningLoggedInOperation = false;

                default -> System.out.println("\nInvalid choice. Please select a valid option.\n");
            }
        }

        return true;

    }

    static int getValidInt(int start, int end, String text) {
        while (true) {
            try {

                System.out.printf(text);
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice < start || choice > end) {
                    throw new IntegerNotInRange(String.format("Invalid input. Please enter a number between %d and %d.%n", start, end));
                }
                return choice;

            } catch (IntegerNotInRange e) {
                System.out.printf("Invalid input. Please enter a number between %d and %d.%n", start, end);
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                sc.nextLine();

            }
        }

    }

    static void displayMainMenu() {

        System.out.println("""

                ==================================================
                                  MONEY MANAGER
                                 BANKING SIMULATOR
                ==================================================

                  Welcome back. Your money, under control.

                --------------------------------------------------
                                    MAIN MENU
                --------------------------------------------------
                  1. Create Account
                  2. Login
                  3. Exit
                --------------------------------------------------
                """);
    }

    static void displayAccountMenu() {
        System.out.println("""

                ==================================================
                                  ACCOUNT MENU
                ==================================================
                  1. Check Balance
                  2. Deposit Money
                  3. Withdraw Money
                  4. Transfer Money
                  5. Transaction History
                  6. Account Details
                  7. Logout
                --------------------------------------------------
                """);
    }

    static void displayBalance(Account account) {
        System.out.printf("""

                ==================================================
                                 ACCOUNT BALANCE
                ==================================================

                  Account Holder    : %s
                  Available Balance : $%.2f

                ==================================================
                """, account.accountOwner.name, account.accountBal);
    }

    static void displayAccountDetail(Account account) {
        System.out.printf("""

                ==================================================
                                 ACCOUNT DETAILS
                ==================================================

                  Account Holder  : %s
                  Account Number  : %d
                  Current Balance : $%.2f

                ==================================================
                """, account.accountOwner.name, account.accountNum, account.accountBal);
    }

    static void displayTransactionHistory(Account account) {

        System.out.println("""

                ==============================================================
                                     TRANSACTION HISTORY
                ==============================================================
                """);

        System.out.printf("  %-20s | %-15s | %15s%n",
                "DATE", "TYPE", "AMOUNT");

        System.out.println("  ------------------------------------------------------------");

        for (Transaction transaction : account.transactions) {
            System.out.printf("  %-20s | %-15s | %15.2f%n",
                    transaction.date,
                    transaction.type,
                    transaction.amount);
        }

        System.out.println("""
                ==============================================================
                """);
    }

}