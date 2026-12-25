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
    
    private IPaddress ipAddress;
    private int differentUsernames;
    
    MultipleAccountWarning(IPaddress ipAddress, int differentUsernames) {
        this.ipAddress = ipAddress;
        this.differentUsernames = differentUsernames;
    }

    public IPaddress getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(IPaddress ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getDifferentUsernames() {
        return differentUsernames;
    }

    public void setDifferentUsernames(int differentUsernames) {
        this.differentUsernames = differentUsernames;
    }
    
    
    
    
    @Override

    public String getInformation() {
        
        return String.format("MULTIPLE ACCOUNT TARGETING DETECTED\n" +
                            "IP: %s\n" +
                            "Different usernames targeted: %d\n" +
                            "Severity: HIGH", this.getIpAddress().getIP(), this.getDifferentUsernames());

    }
}
