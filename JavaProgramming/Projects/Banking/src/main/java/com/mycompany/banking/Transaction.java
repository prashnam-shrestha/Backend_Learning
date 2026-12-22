/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.banking;

/**
 *
 * @author prashnamshrestha
 */
import java.time.LocalDate;

public class Transaction {
    
    LocalDate date;
    TransactionType type;
    double amount;
    
    Transaction(TransactionType type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = LocalDate.now();
    }
    
}
