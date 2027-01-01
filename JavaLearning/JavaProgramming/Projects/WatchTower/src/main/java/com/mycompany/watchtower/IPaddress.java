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

public class IPaddress {
    
    private String IP;
    private ArrayList<Log> ipAddressLogs;
    private ArrayList<Warning> warnings;
    
    IPaddress(String IP) {
        this.IP = IP;
        this.ipAddressLogs = new ArrayList<>();
        this.warnings = new ArrayList<>();
    }

    public String getIP() {
        return IP;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public ArrayList<Log> getIpAddressLogs() {
        return ipAddressLogs;
    }

    public void setIpAddressLogs(ArrayList<Log> ipAddressLogs) {
        this.ipAddressLogs = ipAddressLogs;
    }

    public ArrayList<Warning> getWarnings() {
        return warnings;
    }

    public void setWarnings(ArrayList<Warning> warnings) {
        this.warnings = warnings;
    }
    
    
    
    
    // METHODS
    public void addLog(Log log) { 
        this.getIpAddressLogs().add(log);
    }
    
    public void addWarning(Warning warning) { 
        this.warnings.add(warning);
    }
}
