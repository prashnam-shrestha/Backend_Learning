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
public class InspectTaskMultiple implements Runnable {
    
    private IPaddress ipAddress;
    
    InspectTaskMultiple(IPaddress ipAddress) {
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
        this.inspectDataMultiple(ipAddress);
    }
    
  static boolean inspectDataMultiple(IPaddress ipAddress) {
        
        Set<String> ips = new HashSet<>();
        
        for (Log log: ipAddress.getIpAddressLogs()) {
            ips.add(log.getUser());
            
        }
        if (ips.size() >= 3) {
            ipAddress.getWarnings().add(new MultipleAccountWarning(ipAddress, ips.size()));
            return true;
        }
        return false;
    

    
    }
}   