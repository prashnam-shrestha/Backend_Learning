/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author prashnamshrestha
 */
public class ThreadDetectionEngine {
    
    public void inspectDataBrute(IPaddress ipAddress) {
        
        ArrayList<Log> logs = inspectDateBeforeDetection(ipAddress);
        if (inspectDateBeforeDetection(ipAddress) == null) {
            return;
        }
        
        
        if (!inspectWindow(logs, ipAddress, BruteType.FASTPACED)) {
            inspectWindow(logs, ipAddress, BruteType.SUSTAINED);
        }
        
    }
    
   public boolean inspectDataSuspicious(IPaddress ipAddress) {
        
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
    
   
    public void inspectDataMultiple(IPaddress ipAddress) {
        
        ArrayList<Log> logs = inspectDateBeforeDetection(ipAddress);
        if (inspectDateBeforeDetection(ipAddress) == null) {
            return;
        }
        
        
        if (!inspectWindowMultiple(logs, ipAddress, MultipleType.FASTPACED)) {
            inspectWindowMultiple(logs, ipAddress, MultipleType.SUSTAINED);
        } 
        
    

    
    }
    
  
    public boolean inspectWindowMultiple(ArrayList<Log> logs, IPaddress ipAddress, MultipleType  type) {
        
        int size = logs.size();
        int left = 0;
        int right = 0;
        boolean addAlert = true;
        int alert = 0;
        int windowSize = 15;
        if (type == MultipleType.FASTPACED) {
            windowSize = 15;
        }
        else if (type == MultipleType.SUSTAINED) { windowSize = 1440; } 
    
        Map<String, Integer> usernames = new HashMap<>();
        
        while(right < size && left < size) {
            LocalDateTime leftTime = logs.get(left).getTime();
            LocalDateTime rightTime = logs.get(right).getTime();
            
            if (!rightTime.isBefore(leftTime.plusMinutes(windowSize))) {
                
                if (usernames.size() >= 5 && addAlert) {
                    alert++;
                    addAlert = false;
                    MultipleAccountWarning warning = new MultipleAccountWarning(ipAddress, usernames.size());
                    ipAddress.addWarning(warning);
                }
                String oldUser = logs.get(left).getUser().toLowerCase().trim();
                int count = usernames.getOrDefault(oldUser, 0) - 1;
                if (count <= 0) {
                    usernames.remove(oldUser);
                } else {
                    usernames.put(oldUser, count);
                }
                left++;

                continue;
            }
 
            
            String newUser = logs.get(right).getUser().toLowerCase().trim();
            usernames.merge(newUser, 1, Integer::sum);
            right++;
            if (usernames.size() < 5 ) {
                addAlert = true;
            }

        }
        if (usernames.size() >= 5 && addAlert) {
            alert++;
            addAlert = false;
            MultipleAccountWarning warning = new MultipleAccountWarning(ipAddress, usernames.size());
            ipAddress.addWarning(warning);
        }
        
        if (alert <= 0) {
            return false;
        }
        else {
            return true;
        }
    }
    
    public ArrayList<Log> inspectDateBeforeDetection(IPaddress ipAddress) {
        // Guard clauses: nothing to inspect if there is no IP or no logs
        if (ipAddress == null) {
            return null;
        }

        ArrayList<Log> logsWithSuccess = ipAddress.getIpAddressLogs();
        if (logsWithSuccess == null || logsWithSuccess.isEmpty()) {
            return null;
        }

        // Keep only failed logs with a valid timestamp
        ArrayList<Log> logs = new ArrayList<>();
        for (Log log : logsWithSuccess) {
            if (log != null && !log.isSuccess() && log.getTime() != null) {
                logs.add(log);
            }
        }

        // Early exit: can't hit the 10-attempt warning threshold with fewer than 10 failures
        if (logs.size() < 10) {
            return null;
        }
        return logs;
    }
    
    public boolean inspectWindow(ArrayList<Log> logs, IPaddress ipAddress, BruteType type) {
        
        int size = logs.size();
        int left = 0;
        int right = 0;
        int failureCount = 0;
        boolean addAlert = true;
        int alert = 0;
        int windowSize = 10;
        if (type == BruteType.FASTPACED) {
            windowSize = 10;
        }
        else if (type == BruteType.SUSTAINED) { windowSize = 1440; } 
            
    
        ArrayDeque<Log> failedLogs = new ArrayDeque<>();
        
        while(right < size && left < size) {
            LocalDateTime leftTime = logs.get(left).getTime();
            LocalDateTime rightTime = logs.get(right).getTime();
            
            if (!rightTime.isBefore(leftTime.plusMinutes(windowSize))) {
                
                if (failureCount >= 10 && addAlert) {
                    alert++;
                    addAlert = false;
                    BruteForceWarning warning = new BruteForceWarning(ipAddress, failureCount, new ArrayList<>(failedLogs), type) ;
                    ipAddress.addWarning(warning);
                }
                if(!failedLogs.isEmpty()) {
                    failedLogs.pollFirst();
                }
                left++;
                failureCount--;

                continue;
            }
 
            
            failureCount++;
            failedLogs.add(logs.get(right));
            right++;  
            if (failureCount < 10) {
                addAlert = true;
            }

        }
        if (failureCount >= 10 && addAlert) {
            alert++;
            addAlert = false;
            BruteForceWarning warning = new BruteForceWarning(ipAddress, failureCount, new ArrayList<>(failedLogs), type) ;
            ipAddress.addWarning(warning);
        }
        
        if (alert <= 0) {
            return false;
        }
        else {
            return true;
        }
    }
}
