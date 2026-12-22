/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.banking;

/**
 *
 * @author prashnamshrestha
 */
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

public class Account {
    
    static Random rand = new Random();
    static Scanner sc = new Scanner(System.in);
    
    User accountOwner; 
    int accountNum = 100;
    int accountPin;
    double accountBal;
    ArrayList <Transaction> transactions;
    
    Account(User accountOwner, int accountPin, int accountBal) {
        
        this.accountOwner = accountOwner;
        this.accountPin = accountPin;
        this.accountBal = accountBal;
        accountNum *= 1000;
        accountNum += rand.nextInt(100, 1000);
        this.transactions = new ArrayList<>();
    }
    
    // Deposit
    boolean deposit(double amount, boolean recordTransaction) {

        
        if (amount <= 0 || amount > 100000000) {
            return false;
        }
        else {
            accountBal += amount;
            if (recordTransaction) {
                addTransaction(new Transaction(TransactionType.DEPOSIT, amount));
            }

            return true;
        }
        
    }

    // Withdraw
    boolean withdraw(double amount, boolean recordTransaction) {

        
        if (amount <= 0 || amount > this.accountBal) {
            return false;
        }
        else {
            accountBal -= amount;
            if (recordTransaction) {
                addTransaction(new Transaction(TransactionType.WITHDRAW, amount));
            }
            
            
            return true;
        }
        
    }
    
    // Transfer
    boolean transfer(Account recipient, double amount) {
        
        if (recipient == this) {
            return false;
        }

        if (this.withdraw(amount, false)) { 
            
            if (recipient.deposit(amount, true)) {
                addTransaction(new Transaction(TransactionType.TRANSFER, amount));// Success
                return true;
            }
            else {
                this.deposit(amount, false); // Return the money
                return false;
            }
        }
        else {
            return false;
        }
        
    }
    
    // Transaction
    private void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
     
    
}
