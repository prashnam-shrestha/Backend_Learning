/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.banking;

/**
 *
 * @author prashnamshrestha
 */
import java.util.ArrayList;
import java.util.Random;

public class User {
    
    static Random rand = new Random();
    String name;
    int userID;
    ArrayList<Account> Accounts;
    
    User(String name, int userId) {
        this.name = name;
        this.userID = userId;
        this.Accounts = new ArrayList<>();
    }
    
    void addAccount(Account newAccount) {
        Accounts.add(newAccount);
    }
    
}
