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
    
    private ArrayList<Log> failedLogs;
    private IPaddress ipAddress;
    private int failedAttempts;
    private BruteType type;
    
    
    BruteForceWarning(IPaddress ipAddress, int failedAttempts, ArrayList<Log> failedLogs, BruteType type) {
        this.ipAddress = ipAddress;
        this.failedAttempts = failedAttempts;
        this.failedLogs = failedLogs;
        this.type = type;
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

    public ArrayList<Log> getFailedLogs() {
        return failedLogs;
    }

    public void setFailedLogs(ArrayList<Log> failedLogs) {
        this.failedLogs = failedLogs;
    }
    
    public BruteType getType() {
        return type;
    }   
    
    
    
    
    @Override

    public String getInformation() {
        
        return String.format("BRUTE FORCE DETECTED\n" +
                            "IP: %s\n" +
                            "Failed attempts: %d\n" +
                            "Severity: HIGH", this.getIpAddress().getIP(), this.getFailedAttempts());

    }
    
    
}
