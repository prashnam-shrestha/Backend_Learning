/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.watchtower;

import java.util.ArrayList;
import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author prashnamshrestha
 */
public class WatchTowerTest {
    
    @Test 
    void parseDataShouldAddLogs() {
        
        Log testLog = new Log("2008-01-10 0:00:00", "199.999.999", "admintest", true);
        ArrayList<Log> logs = new ArrayList<>();
        logs.add(testLog);
        
        HashMap<String, IPaddress> data = WatchTower.parseData(logs);
        
        assertEquals(1, data.size());
        assertTrue(data.containsKey("199.999.999"));
        assertTrue(data.get("199.999.999").getIP().equals("199.999.999"));
        
        
    }
    
    @Test
    void fourFailuresDoNotTriggerAlert() {
        IPaddress testIP = new IPaddress("199.999.999");
        InspectTaskBrute task1;
        Thread thread1;
        
        for (int i = 1; i <= 4; i++) {
           testIP.addLog(new Log(String.format("2008-01-10 0:00:0%d", i), "199.999.999", "admintest", false)); 
        }
        
        task1 = new InspectTaskBrute(testIP);
        thread1 = new Thread(task1);
        thread1.start();
        try {
            thread1.join();
        }
         catch (InterruptedException e) {
             return;
         }

         // Should have no alerts
         assertEquals(0, testIP.getWarnings().size());
    }
    @Test
    void fiveFailuresTriggerOneAlert() {
        IPaddress testIP = new IPaddress("199.999.911");
        InspectTaskBrute task1;
        Thread thread1;
        
        for (int i = 0; i < 5; i++) {
           testIP.addLog(new Log(String.format("2008-01-10 0:00:0%d", i), "199.999.911", "admintest", false)); 
        }
        
        task1 = new InspectTaskBrute(testIP);
        thread1 = new Thread(task1);
        thread1.start();
        try {
            thread1.join();
        }
         catch (InterruptedException e) {
             return;
         }

        // Should have 1 alert
        BruteForceWarning warning = (BruteForceWarning) testIP.getWarnings().get(0);
        assertEquals(1, testIP.getWarnings().size());
        assertEquals(5, warning.getFailedAttempts());

        }

    
    @Test
    void twentyFailuresStillTriggerOneAlert() {
        IPaddress testIP = new IPaddress("199.999.922");
        InspectTaskBrute task1;
        Thread thread1;
        
        for (int i = 0; i < 20; i++) {
           testIP.addLog(new Log(String.format("2008-01-10 0:00:0%d", i), "199.999.922", "admintest", false)); 
        }
        
        task1 = new InspectTaskBrute(testIP);
        thread1 = new Thread(task1);
        thread1.start();
        try {
            thread1.join();
        }
         catch (InterruptedException e) {
             return;
         }

        // Should have 1 alert
        BruteForceWarning warning = (BruteForceWarning) testIP.getWarnings().get(0);
        assertEquals(1, testIP.getWarnings().size());
        assertEquals(20, warning.getFailedAttempts());

    }
    
    
    @Test
    void successfulLoginsDoNotTriggerAlert() {
        IPaddress testIP = new IPaddress("199.999.933");
        InspectTaskBrute task1;
        Thread thread1;
        
        for (int i = 0; i < 5; i++) {
           testIP.addLog(new Log(String.format("2008-01-10 0:00:0%d", i), "199.999.933", "admintest", true)); 
        }
        
        task1 = new InspectTaskBrute(testIP);
        thread1 = new Thread(task1);
        thread1.start();
        try {
            thread1.join();
        }
         catch (InterruptedException e) {
             return;
         }

        // Should have 0 alert
        assertEquals(0, testIP.getWarnings().size());

    } 
        
    @Test
    void fiveFailureAcrossFiveIPDoNotTriggerAlert() {
        InspectTaskBrute task1;
        Thread thread1;
        
        ArrayList<Log> logs = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            logs.add(new Log("2008-01-10 0:00:00", String.format("199.999.99%d", i), "admintest", false));
        }
        
        HashMap<String, IPaddress> data = WatchTower.parseData(logs);
        
        for (IPaddress testIP: data.values()) { // Inspect data

            task1 = new InspectTaskBrute(testIP);
            thread1 = new Thread(task1);
            
            thread1.start();
               
            try {
                thread1.join();
            }
            catch (InterruptedException e) {
                System.out.println("Thread interupted");
                return;
            }
            
            assertEquals(0, testIP.getWarnings().size());
        }
        
    } 
    
    @Test
    void emptyLogListDoNotCauseError() {
        ArrayList<Log> logs = new ArrayList<>();
        HashMap<String, IPaddress> data = WatchTower.parseData(logs);
        assertEquals(0, data.size());
    }
    
    @Test
    void emptyFileDoNotCauseError() {
        ArrayList<Log> logs = new ArrayList<>();
        String filePath = "/Users/prashnamshrestha/Developer/BackendLearning/JavaLearning/JavaProgramming/Projects/WatchTower/src/test/java/com/mycompany/watchtower/emptyFileForTest.txt";
        
        boolean empty = WatchTower.loadLogs(filePath, logs, '|');
        assertTrue(!empty);
    }

    
    

    
    
    
}
