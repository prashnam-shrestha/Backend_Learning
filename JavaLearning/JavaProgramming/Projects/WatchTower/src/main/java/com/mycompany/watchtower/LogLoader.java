/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.watchtower;

import static com.mycompany.watchtower.WatchTower.linesAccepted;
import static com.mycompany.watchtower.WatchTower.linesRead;
import static com.mycompany.watchtower.WatchTower.linesRejected;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


/**
 *
 * @author prashnamshrestha
 */
public class LogLoader {
    
    public  LoadLogReturn loadLogs(String filePath, ArrayList<Log> logs, char seperatedBy) {

        LogParser logParser = new LogParser();

        boolean added = false;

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

        // Return the appropriate loading result.
        if (added) {
            return LoadLogReturn.OK;
        }
        else {
            return LoadLogReturn.EMPTY;
        }
    }
    
}
