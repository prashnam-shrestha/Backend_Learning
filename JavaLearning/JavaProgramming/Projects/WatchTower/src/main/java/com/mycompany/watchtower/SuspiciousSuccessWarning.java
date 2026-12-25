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
    
    private IPaddress ipAddress;
    private int failedAttempts;
    
    SuspiciousSuccessWarning(IPaddress ipAddress, int failedAttempts) {
        this.ipAddress = ipAddress;
        this.failedAttempts = failedAttempts;
    }

    public IPaddress getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(IPaddress ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }
    
    
    
    @Override

    public String getInformation() {
        
        return String.format("SUSPICIOUS SUCCESSFUL LOGIN\n" +
                            "IP: %s\n" +
                            "Failed attempts before success: %d\n"
                            , this.getIpAddress().getIP(), this.getFailedAttempts());

    }
        
    
}