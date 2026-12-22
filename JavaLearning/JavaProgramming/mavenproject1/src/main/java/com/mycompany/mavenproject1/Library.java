/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.ArrayList;

/**
 *
 * @author prashnamshrestha
 */
import java.util.ArrayList;
public class Library {
    
    String name;
    int year;
    ArrayList <Book> books;
    
    Library(String name, int year, ArrayList<Book> books) {
        this.name = name;
        this.year = year;
        this.books = books;
    }
    
    void displayInfo() {
        System.out.printf("The %d %s\n", year, name);
        System.out.println("Book available: ");
        
        for (Book book: books) {
            System.out.println(book);
        }
    }
}
