/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author prashnamshrestha
 */
public class InspectTaskSuspecious implements Runnable {
    
    private IPaddress ipAddress;
    
    InspectTaskSuspecious(IPaddress ipAddress) {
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
        this.inspectDataSuspicious(ipAddress);
    }
    
   static boolean inspectDataSuspicious(IPaddress ipAddress) {
        
        int highest = 0;
        int failedAttempt = 0;
        
        for (Log log: ipAddress.getIpAddressLogs()) {
            if (log.isSuccess()) {
                if (failedAttempt > highest) {
                    highest = failedAttempt;
                }
                failedAttempt = 0;
            }
            else {
                failedAttempt++;
            }
            
        }
        if (highest >= 5) {
            ipAddress.getWarnings().add(new SuspiciousSuccessWarning(ipAddress, highest));
            return true;
        }
        return false;
    }
}  
