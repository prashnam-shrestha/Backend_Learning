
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

        String filePath = input.getValidString("FilePath: ");

        if (filePath == null) {
            LOGGER.severe("File access failed. Unable to open file.");
            return;
        }

        char seperatedBy = input.getValidChar("Separated by?: ");

        LOGGER.info("WatchTower initialized successfully.");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.severe("Thread execution interrupted.");
            return;
        }

        LoadLogReturn feedback = logLoader.loadLogs(filePath, logs, seperatedBy);

        if (feedback == LoadLogReturn.NOT_FOUND || feedback == LoadLogReturn.FINALERROR) {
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

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.severe("Thread execution interrupted.");
            return;
        }

        logs.sort(Comparator.comparing(Log::getTime));

        HashMap<String, IPaddress> data = logParser.parseData(logs);

        for (IPaddress ipAddress : data.values()) {
            engine.inspectDataBrute(ipAddress);
            engine.inspectDataMultiple(ipAddress);
            engine.inspectDataSuspicious(ipAddress);
        }

        // Generate and export security report
        new ReportPrinter().print(data, linesRead, linesAccepted, linesRejected);
    }
}
