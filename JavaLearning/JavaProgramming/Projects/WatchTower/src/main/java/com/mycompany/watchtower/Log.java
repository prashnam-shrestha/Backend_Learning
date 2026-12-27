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
    
    
    private LocalDateTime time;
    private String IP;
    private String user;
    private boolean success;
    
    Log(LocalDateTime time, String IP, String user, boolean success) {
        this.time = time;
        this.IP = IP;
        this.user = user;
        this.success = success;
                
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public String getIP() {
        return IP;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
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
