/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author prashnamshrestha
 */
import java.io.*;

public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
         
        try(FileWriter writer = new FileWriter("test.txt")) {
            writer.write("HELLO THIS IS MY ASS");
            System.out.println("File has been written");
        }
        catch(FileNotFoundException e) {
            System.out.println("Could not locate file");
        }
        catch(IOException e) {
            System.out.println("Could not write file");
        }
        
        
    }
    
    
}
