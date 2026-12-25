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
    
    private IPaddress ipAddress;
    private int failedAttempts;
    
    
    BruteForceWarning(IPaddress ipAddress, int failedAttempts) {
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
        
        return String.format("BRUTE FORCE DETECTED\n" +
                            "IP: %s\n" +
                            "Failed attempts: %d\n" +
                            "Severity: HIGH", this.getIpAddress().getIP(), this.getFailedAttempts());

    }
}
