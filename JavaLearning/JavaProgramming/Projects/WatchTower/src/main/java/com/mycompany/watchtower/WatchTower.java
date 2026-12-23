/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.watchtower;

/**
 *
 * @author prashnamshrestha
 */
import java.time.*;
import java.util.ArrayList;

public class WatchTower {

    public static void main(String[] args) {
        
        ArrayList<Log> logs = new ArrayList<>();

        String ip = "192.168.1.105";

        logs.add(new Log(LocalTime.of(10, 0), ip, "admin1", false));
        logs.add(new Log(LocalTime.of(10, 1), ip, "admin2", false));
        logs.add(new Log(LocalTime.of(10, 2), ip, "admin1", false));
        logs.add(new Log(LocalTime.of(10, 3), ip, "admin3", false));
        logs.add(new Log(LocalTime.of(10, 4), ip, "admin3", false));
        logs.add(new Log(LocalTime.of(10, 5), ip, "admin5", false));
        logs.add(new Log(LocalTime.of(10, 6), ip, "admin4", true));
        logs.add(new Log(LocalTime.of(10, 7), ip, "admin4", false));
        logs.add(new Log(LocalTime.of(10, 8), ip, "admin5", true));
        logs.add(new Log(LocalTime.of(10, 9), ip, "admin5", true));
        
        
        
//        BruteForceWarning bruteForce = new BruteForceWarning();
//        System.out.println(bruteForce.inspectData(logs));

//        MultipleAccountWarning warning = new MultipleAccountWarning();
//        System.out.println(warning.inspectData(logs));

        
        SuspiciousSuccessWarning warning = new SuspiciousSuccessWarning();
        System.out.println(warning.inspectData(logs));
        
        
    }
}
