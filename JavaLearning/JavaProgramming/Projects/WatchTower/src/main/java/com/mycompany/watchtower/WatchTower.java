/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
import java.time.*;
import java.time.format.*;
import java.io.*;
import java.util.*;

public class WatchTower {

    public static GetValidInput input = new GetValidInput();
    
    public static void main(String[] args) { 
        
        ArrayList<Log> logs = new ArrayList<>();
        
      // /Users/prashnamshrestha/Downloads/watchtower_test_cases.txt
        
        String filePath = input.getValidString("FilePath: "); // command line pass
        if (filePath == null) {
            System.out.println("Sorry cannot open a file");
            return;
        }
        char seperatedBy = input.getValidChar("Seperated by?: ");
        

        
        LoadLogReturn feedback = loadLogs(filePath, logs, seperatedBy);
        
        if (feedback == LoadLogReturn.NOT_FOUND) {
            return;
        }
        if (feedback == LoadLogReturn.FINALERROR) {
            return;
        }
        

        logs.sort(Comparator.comparing(Log::getTime)); // Sort the data by date;

        HashMap<String, IPaddress> data = parseData(logs);  // Parse data
        
        
        for (IPaddress ipAddress: data.values()) { // Inspect data
            inspectDataBrute(ipAddress);
            inspectDataMultiple(ipAddress);
            inspectDataSuspicious(ipAddress);
        }
        
        
        displayReport(data); // Display report
        
        // GENERATE .TXT file for REPORT
        
        
        
        
    }
    

    static LoadLogReturn loadLogs(String filePath, ArrayList<Log> logs, char seperatedBy) {

        LogParser logParser = new LogParser();

        boolean added = false;

        // Track the number of lines read and accepted.
        int linesRead = 0;
        int linesAccepted = 0;

        // Store rejected line numbers and their rejection reasons.
        HashMap<Integer, String> linesRejected = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line = reader.readLine();

            while (line != null) {

                // Count every line, including blank lines.
                linesRead++;

                // Ignore blank lines.
                if (line.isBlank()) {
                    line = reader.readLine();
                    continue;
                }

                Log log = null;

                // Attempt to parse the current line.
                try {
                    log = logParser.parse(line, seperatedBy);
                }
                catch (MalformedLogException e) {

                    // Record the line number and reason if parsing fails.
                    linesRejected.put(linesRead, e.getMessage());
                }

                // Add successfully parsed logs to the collection.
                if (log != null) {
                    added = true;
                    logs.add(log);
                    linesAccepted++;
                }

                // Move to the next line.
                line = reader.readLine();
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found!");
            return LoadLogReturn.NOT_FOUND;
        }
        catch (IOException e) {
            System.out.println("Something went wrong!");
            return LoadLogReturn.FINALERROR;
        }

        // Display the loading summary and rejected lines.
        displayLoadLogsReport(linesRead, linesAccepted, linesRejected);

        // Return the appropriate loading result.
        if (added) {
            return LoadLogReturn.OK;
        }
        else {
            return LoadLogReturn.EMPTY;
        }
    }

     
    static void displayLoadLogsReport(int linesRead, int accepted, HashMap<Integer ,String> linesRejected) {
        
        int size = linesRejected.size();
        System.out.printf("%d Read, %d Accepted, %d Rejected\n", linesRead, accepted, size);
        System.out.println("Rejected lines: ");
        
        for (Integer i: linesRejected.keySet()) {
             System.out.printf("Line %d: %s\n", i, linesRejected.get(i));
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
    
   
  static boolean inspectDataMultiple(IPaddress ipAddress) {
        
        Set<String> usernames = new HashSet<>();
        
        for (Log log: ipAddress.getIpAddressLogs()) {
            if (!log.isSuccess()) {
              usernames.add(log.getUser());  
            }  
        }
        if (usernames.size() >= 3) {
            ipAddress.getWarnings().add(new MultipleAccountWarning(ipAddress, usernames.size()));
            return true;
        }
        return false;
    

    
    }
  
   

    static boolean inspectDataBrute(IPaddress ipAddress) {

        ArrayList<Log> logs = ipAddress.getIpAddressLogs();
        int size = logs.size();

        if (size < 5) {
            return false;
        }

        int left = 0;
        int right = 0;
        int alert = 0;
        int failAttempt = 0;

        while (right < size) {

            LocalDateTime leftTime = logs.get(left).getTime();
            LocalDateTime rightTime = logs.get(right).getTime();

            // If the window is bigger than 60 seconds,
            // remove the leftmost log.
            if (rightTime.isAfter(leftTime.plusSeconds(60))) {

                if (!logs.get(left).isSuccess()) {
                    failAttempt--;
                }

                left++;
                continue;
            }

            // Count the current right log if it failed.
            if (!logs.get(right).isSuccess()) {
                failAttempt++;
            }

            // Five or more failures inside the window.
            if (failAttempt >= 5) {
                alert++;
                ipAddress.getWarnings().add(
                    new BruteForceWarning(ipAddress, failAttempt)
                );
            }

            // Move to the next log.
            right++;
        }

        return alert > 0;
    }

   

    
  
}
