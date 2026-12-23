/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
import java.time.*;

public class Log {
    
    LocalTime time;
    String IP;
    String user;
    boolean success;
    
    Log(LocalTime time, String IP, String user, boolean success) {
        this.time = time;
        this.IP = IP;
        this.user = user;
        this.success = success;
                
    }
    
    public String toString() {
        String status;
        if (this.success) {
            status = "SUCCESS";
        }
        else {status = "FAILED";};
        
        return String.format("%s | %s | %s | %s\n", time, IP, user, status);
    }
    
}
