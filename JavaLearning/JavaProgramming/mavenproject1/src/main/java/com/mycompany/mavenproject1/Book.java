/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
public class Book {
    
    String title;
    int pages;
    
    Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }
    
    public String toString() {
        return title + " | " + pages + " pages";
    }
}
