/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */

import java.util.*;
import java.util.logging.*;

public class WatchTower {
    
    public static final Logger LOGGER = Logger.getLogger(WatchTower.class.getName());

    public static GetValidInput input = new GetValidInput();

    // Filled by loadLogs, used by the report
    static int linesRead = 0;
    static int linesAccepted = 0;
    static HashMap<Integer, String> linesRejected = new HashMap<>();
    
    public static void main(String[] args) { 
        
        LogLoader logLoader = new LogLoader();
        LogParser logParser = new LogParser();
        ThreadDetectionEngine engine = new ThreadDetectionEngine();
        ArrayList<Log> logs = new ArrayList<>();
        
      // /Users/prashnamshrestha/Downloads/watchtower_test_cases.txt
        
        String filePath = input.getValidString("FilePath: "); // command line pass
        if (filePath == null) {
            LOGGER.severe("File access failed. Unable to open file.");
            return;
        }
        char seperatedBy = input.getValidChar("Separated by?: ");
        
        LOGGER.info("WatchTower initialized successfully.");
        
        try {
           Thread.sleep(1000); 
        }
        catch (InterruptedException e) {
            LOGGER.severe("Thread execution interrupted.");
        }
        
        LoadLogReturn feedback = logLoader.loadLogs(filePath, logs, seperatedBy);
        
        if (feedback == LoadLogReturn.NOT_FOUND) {
            return;
        }
        if (feedback == LoadLogReturn.FINALERROR) {
            return;
        }
        LOGGER.info("Reading input file...");
        
        try {
            System.out.print("■■");
            for (int i = 0; i < 4; i++) {
                Thread.sleep(1000);
                System.out.print("■■");

            }
            System.out.print(" 100%\n");

         }
         catch (InterruptedException e) {
             LOGGER.severe("Thread execution interrupted.");;
         }
       

        logs.sort(Comparator.comparing(Log::getTime)); // Sort the data by date;

        HashMap<String, IPaddress> data = logParser.parseData(logs);  // Parse data
        
        
        for (IPaddress ipAddress: data.values()) { // Inspect data
            engine.inspectDataBrute(ipAddress);
            engine.inspectDataMultiple(ipAddress);
            engine.inspectDataSuspicious(ipAddress);
        }
        
        
        new ReportPrinter().print(data, linesRead, linesAccepted, linesRejected); // Display report
        
        // GENERATE .TXT file for REPORT
        
        
        
        
    }
    

   
         
        
}