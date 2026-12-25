/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
import java.io.*;
import java.util.*;

public class WatchTower {

    public static GetValidInput input = new GetValidInput();
    
    public static void main(String[] args) { 
        ArrayList<Log> logs = new ArrayList<>();
       
        
        String filePath = "/Users/prashnamshrestha/Downloads/watchtower_test_cases.txt";
        char seperatedBy = input.getValidChar("Seperated by?: ");
        
        boolean empty = loadLogs(filePath, logs, seperatedBy);

        logs.sort(Comparator.comparing(Log::getTime)); // Sort the data by date;

        HashMap<String, IPaddress> data = parseData(logs);  // Parse data
        
        InspectTaskBrute task1;
        InspectTaskMultiple task2;
        InspectTaskSuspecious task3;
        Thread thread1;
        Thread thread2;
        Thread thread3;
        
        for (IPaddress ipAddress: data.values()) { // Inspect data

            task1 = new InspectTaskBrute(ipAddress);
            task2 = new InspectTaskMultiple(ipAddress);
            task3 = new InspectTaskSuspecious(ipAddress);
            
            thread1 = new Thread(task1);
            thread2 = new Thread(task2);
            thread3 = new Thread(task3);
            
            thread1.start();
            thread2.start();
            thread3.start();
               
            try {
                thread1.join();
                thread2.join();
                thread3.join();
            }
            catch (InterruptedException e) {
                System.out.println("Thread interupted");
                return;
            }
        }
        
        
        displayReport(data); // Display report
        
        // GENERATE .TXT file for REPORT
        
        
        
        
    }
    
    static boolean loadLogs(String filePath, ArrayList<Log> logs, char seperatedBy) {

        boolean added = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            
            String line = reader.readLine();
            while (line != null) {
                
                int size = line.length();
                int left = 0;
                int count = 0;
                String dateTime = null;
                String IP = null;
                String user = null;
                boolean success = false;

                for (int i = 0; i < size; i++) {

                    String value = null;

                    if (line.charAt(i) == seperatedBy ) {
                        value = line.substring(left,i).toLowerCase().trim();
                        left = i + 1;
                    }

                    if (value != null) {
                        switch(count) {
                            case 0 -> dateTime = value;
                            case 1 -> IP = value;
                            case 2 -> user = value;
                        }
                        count ++;

                    } 
                }
                
                // Extract the last value (SUCCESS / FAILED)
                String value = line.substring(left).toLowerCase().trim();

                if (value.equals("success")) {
                    success = true;
                } else if (value.equals("failed")) {
                    success = false;
                } else {
                    // Invalid record
                    line = reader.readLine();
                    continue;
                }
                
                if (!(dateTime == null || IP == null || user == null)) {
                    logs.add(new Log(dateTime, IP, user, success));
                    added = true;
                }

                line = reader.readLine();
            }
            
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
        catch (IOException e) {
            System.out.println("Something went wrong!");
        }
        if (added) {
            return true;
        } 
        else {
            return false;
        }
        
    }
    
    // AI MADE IT LOOK PRETTY {............
    
    static void displayReport(HashMap<String, IPaddress> data) {
        String thin = "─".repeat(60), thick = "═".repeat(60), pad = " ".repeat(20);
        String row = "│%-60.60s│%n";

        System.out.println("\n╔" + thick + "╗");
        System.out.println("║" + pad + " \uD83D\uDEE1 WATCHTOWER v1.0 " + pad + "║");
        System.out.println("║" + pad + "SECURITY SCAN REPORT" + pad + "║");
        System.out.println("╚" + thick + "╝");

        for (IPaddress ip : data.values()) {
            System.out.println("\n┌" + thin + "┐");
            System.out.printf(row, "  🌐 IP ADDRESS: " + ip.getIP());
            System.out.printf(row, "  ⚠ WARNINGS: " + ip.getWarnings().size());
            System.out.println("├" + thin + "┤");

            for (Warning warning : ip.getWarnings()) {
                String[] details = warning.getInformation().split("\\R");

                for (int i = 0; i < details.length; i++) {
                    String indent = i == 0 ? "  " : "     ";
                    String text = ((i == 0 ? "⚠ " : "") + details[i]).replace("\uFE0F", "").trim();
                    int max = 58 - indent.length();

                    while (text.length() > max) {
                        int space = text.lastIndexOf(' ', max);
                        int cut = space > 0 ? space : max;
                        System.out.printf(row, indent + text.substring(0, cut).trim());
                        text = text.substring(cut).trim();
                    }
                    System.out.printf(row, indent + text);
                }
                System.out.printf(row, "");
            }
            System.out.println("└" + thin + "┘");
        }

        System.out.println("\n" + " ".repeat(14) + "🛡️ END OF WATCHTOWER SCAN");
        System.out.println("=".repeat(62) + "\n");
    }
    
  // .................} TILL HERE 


    
    static HashMap<String, IPaddress> parseData(ArrayList<Log> logs) {
        
        // Has all unique ip address
        Set<String> ips= new HashSet<>();
        
        HashMap<String, IPaddress> ipAddress = new HashMap<>();
        
        
        // Add all unique IP ADDRESSES (string)
        for (Log log: logs) {
            ips.add(log.getIP());
        }
        
        // MAKE EMPTY IP ADDRESS (object) FOR EACH IP ADDRESS (string)
        for (String ip: ips) {
            ipAddress.put(ip, new IPaddress(ip));
        }
        
        for (Log log: logs) {
            ipAddress.get(log.getIP()).addLog(log);
        }
        
        return ipAddress;
    }
    
}
