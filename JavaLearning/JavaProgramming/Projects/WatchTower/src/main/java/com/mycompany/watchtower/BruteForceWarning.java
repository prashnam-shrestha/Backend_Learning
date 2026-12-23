/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
import java.util.ArrayList;
public class BruteForceWarning extends Warning {
    
    @Override
    public int inspectData(ArrayList <Log> data) {
        
        int highest = 0;
        int failAttempt = 0;
        
        for (Log log: data) {
            
            if (!log.success) {
                failAttempt ++;
                
                if (failAttempt > highest) {
                    highest = failAttempt;
                }
                
            } else {
                failAttempt = 0;
            }
             
            
        }
        return highest;
    }
}
