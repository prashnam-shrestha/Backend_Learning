package com.mycompany.watchtower;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.time.LocalDateTime;

public class WatchTowerTest {

    // Test whether parseData correctly groups logs by IP address
    @Test
    void parseDataShouldAddLogs() {

        Log testLog = new Log(
            LocalDateTime.parse("2008-01-10T00:00:00"),
            "199.999.999",
            "admintest",
            true
        );

        ArrayList<Log> logs = new ArrayList<>();
        logs.add(testLog);

        HashMap<String, IPaddress> data = WatchTower.parseData(logs);

        assertEquals(1, data.size());
        assertTrue(data.containsKey("199.999.999"));
        assertEquals("199.999.999", data.get("199.999.999").getIP());
        assertEquals(1, data.get("199.999.999").getIpAddressLogs().size());
    }


    // Four consecutive failures should not trigger an alert
    @Test
    void fourFailuresDoNotTriggerAlert() {

        IPaddress testIP = new IPaddress("199.999.999");

        for (int i = 1; i <= 4; i++) {
            testIP.addLog(new Log(
                LocalDateTime.parse(String.format("2008-01-10T00:00:0%d", i)),
                "199.999.999",
                "admintest",
                false
            ));
        }

        boolean result = WatchTower.inspectDataBrute(testIP);

        assertFalse(result);
        assertEquals(0, testIP.getWarnings().size());
    }


    // Five consecutive failures should trigger one alert
    @Test
    void fiveFailuresTriggerOneAlert() {

        IPaddress testIP = new IPaddress("199.999.911");

        for (int i = 0; i < 5; i++) {
            testIP.addLog(new Log(
                LocalDateTime.parse(String.format("2008-01-10T00:00:0%d", i)),
                "199.999.911",
                "admintest",
                false
            ));
        }

        boolean result = WatchTower.inspectDataBrute(testIP);

        assertTrue(result);
        assertEquals(1, testIP.getWarnings().size());

        BruteForceWarning warning =
            (BruteForceWarning) testIP.getWarnings().get(0);

        assertEquals(5, warning.getFailedAttempts());
    }


    // Twenty consecutive failures should still trigger only one alert
    @Test
    void twentyFailuresStillTriggerOneAlert() {

        IPaddress testIP = new IPaddress("199.999.922");

        for (int i = 0; i < 20; i++) {
            testIP.addLog(new Log(
                LocalDateTime.parse(String.format(
                    "2008-01-10T00:%02d:00", i
                )),
                "199.999.922",
                "admintest",
                false
            ));
        }

        boolean result = WatchTower.inspectDataBrute(testIP);

        assertTrue(result);
        assertEquals(1, testIP.getWarnings().size());

        BruteForceWarning warning =
            (BruteForceWarning) testIP.getWarnings().get(0);

        assertEquals(20, warning.getFailedAttempts());
    }


    // T4: 3 failures, 1 success, 2 failures for one IP -> 1 alert, count 5
    @Test
    void threeFailuresOneSuccessTwoFailuresTriggerOneAlert() {

        IPaddress testIP = new IPaddress("199.999.944");

        testIP.addLog(new Log(LocalDateTime.parse("2008-01-10T00:00:01"), "199.999.944", "admin", false));
        testIP.addLog(new Log(LocalDateTime.parse("2008-01-10T00:00:02"), "199.999.944", "admin", false));
        testIP.addLog(new Log(LocalDateTime.parse("2008-01-10T00:00:03"), "199.999.944", "admin", false));
        testIP.addLog(new Log(LocalDateTime.parse("2008-01-10T00:00:04"), "199.999.944", "admin", true));
        testIP.addLog(new Log(LocalDateTime.parse("2008-01-10T00:00:05"), "199.999.944", "admin", false));
        testIP.addLog(new Log(LocalDateTime.parse("2008-01-10T00:00:06"), "199.999.944", "admin", false));

        boolean result = WatchTower.inspectDataBrute(testIP);

        assertTrue(result);
        assertEquals(1, testIP.getWarnings().size());

        BruteForceWarning warning =
            (BruteForceWarning) testIP.getWarnings().get(0);

        assertEquals(5, warning.getFailedAttempts());
    }


    // T5: 5 failures on five different usernames, one IP -> 1 alert, count 5
    @Test
    void fiveFailuresAcrossFiveUsernamesTriggerOneAlert() {

        IPaddress testIP = new IPaddress("199.999.955");
        String[] users = {"root", "admin", "guest", "test", "ubuntu"};

        for (int i = 0; i < users.length; i++) {
            testIP.addLog(new Log(
                LocalDateTime.parse(String.format("2008-01-10T00:00:0%d", i)),
                "199.999.955",
                users[i],
                false
            ));
        }

        boolean result = WatchTower.inspectDataBrute(testIP);

        assertTrue(result);
        assertEquals(1, testIP.getWarnings().size());

        BruteForceWarning warning =
            (BruteForceWarning) testIP.getWarnings().get(0);

        assertEquals(5, warning.getFailedAttempts());
    }


    // Successful logins should not trigger a brute-force alert
    @Test
    void successfulLoginsDoNotTriggerAlert() {

        IPaddress testIP = new IPaddress("199.999.933");

        for (int i = 0; i < 5; i++) {
            testIP.addLog(new Log(
                LocalDateTime.parse(String.format("2008-01-10T00:00:0%d", i)),
                "199.999.933",
                "admintest",
                true
            ));
        }

        boolean result = WatchTower.inspectDataBrute(testIP);

        assertFalse(result);
        assertEquals(0, testIP.getWarnings().size());
    }


    // Five failures distributed across five different IPs should not trigger alerts
    @Test
    void fiveFailuresAcrossFiveIPDoNotTriggerAlert() {

        ArrayList<Log> logs = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            logs.add(new Log(
                LocalDateTime.parse("2008-01-10T00:00:00"),
                String.format("199.999.99%d", i),
                "admintest",
                false
            ));
        }

        HashMap<String, IPaddress> data = WatchTower.parseData(logs);

        for (IPaddress testIP : data.values()) {

            boolean result = WatchTower.inspectDataBrute(testIP);

            assertFalse(result);
            assertEquals(0, testIP.getWarnings().size());
        }
    }


    // T7: 2 IPs with 5 failures each, lines mixed together -> 2 alerts
    @Test
    void twoIPsWithFiveFailuresMixedTriggerTwoAlerts() {

        ArrayList<Log> logs = new ArrayList<>();
        String ipA = "199.999.966";
        String ipB = "199.999.977";

        for (int i = 0; i < 5; i++) {
            logs.add(new Log(
                LocalDateTime.parse(String.format("2008-01-10T00:00:%02d", i * 2)),
                ipA,
                "userA",
                false
            ));
            logs.add(new Log(
                LocalDateTime.parse(String.format("2008-01-10T00:00:%02d", i * 2 + 1)),
                ipB,
                "userB",
                false
            ));
        }

        HashMap<String, IPaddress> data = WatchTower.parseData(logs);

        assertEquals(2, data.size());

        int alerts = 0;
        for (IPaddress ip : data.values()) {
            if (WatchTower.inspectDataBrute(ip)) {
                alerts++;
                assertEquals(1, ip.getWarnings().size());
                BruteForceWarning warning = (BruteForceWarning) ip.getWarnings().get(0);
                assertEquals(5, warning.getFailedAttempts());
            }
        }

        assertEquals(2, alerts);
    }


    // An empty log list should produce an empty HashMap
    @Test
    void emptyLogListDoNotCauseError() {

        ArrayList<Log> logs = new ArrayList<>();

        HashMap<String, IPaddress> data = WatchTower.parseData(logs);

        assertEquals(0, data.size());
    }


    // An empty file should not cause an error
    @Test
    void emptyFileDoNotCauseError(@TempDir Path tempDir) throws IOException {
        Path emptyFile = Files.createFile(tempDir.resolve("empty.txt"));
        ArrayList<Log> logs = new ArrayList<>();

        LoadLogReturn feedback = WatchTower.loadLogs(emptyFile.toString(), logs, '|');

        assertEquals(LoadLogReturn.EMPTY, feedback);
        assertEquals(0, logs.size());
    }

}
