/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
import java.util.*;
import java.util.ArrayList;

public class MultipleAccountWarning extends Warning {
    
    @Override
    public int inspectData(ArrayList <Log> data) {
        
        Set<String> ips = new HashSet<>();
        
        for (Log log: data) {
            ips.add(log.user);
            
        }
        return ips.size();
    }
}
