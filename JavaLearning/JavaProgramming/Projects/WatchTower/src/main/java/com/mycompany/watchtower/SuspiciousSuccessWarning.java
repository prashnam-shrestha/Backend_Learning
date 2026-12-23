/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author prashnamshrestha
 */
public class SuspiciousSuccessWarning extends Warning {
    
    @Override
    public int inspectData(ArrayList <Log> data) {
        
        int highest = 0;
        int failedAttempt = 0;
        
        for (Log log: data) {
            if (log.success) {
                if (failedAttempt > highest) {
                    highest = failedAttempt;
                }
                failedAttempt = 0;
            }
            else {
                failedAttempt++;
            }
            
        }
        return highest >= 5 ? highest : 0;
    }
}