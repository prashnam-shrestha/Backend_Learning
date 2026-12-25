/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
public class InspectTaskBrute implements Runnable {
    
    private IPaddress ipAddress;
    
    InspectTaskBrute(IPaddress ipAddress) {
        this.ipAddress = ipAddress;
    }

    public IPaddress getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(IPaddress ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    
    @Override
    public void run() {
        this.inspectDataBrute(ipAddress);
    }
    
   static boolean inspectDataBrute(IPaddress ipAddress) {
        
        int highest = 0;
        int failAttempt = 0;
        
        for (Log log: ipAddress.getIpAddressLogs()) {
            
            if (!log.isSuccess()) {
                failAttempt ++;
                
                if (failAttempt > highest) {
                    highest = failAttempt;
                }
                
            } else {
                failAttempt = 0;
            }
             
            
        }
        if (highest >= 5){
            ipAddress.getWarnings().add(new BruteForceWarning(ipAddress, highest));
            
            return true;
        }
        return false;
    }

    
}
