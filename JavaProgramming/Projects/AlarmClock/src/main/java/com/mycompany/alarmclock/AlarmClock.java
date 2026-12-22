/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.alarmclock;

/**
 *
 * @author prashnamshrestha
 */
import java.time.format.*;
import java.time.*;

public class AlarmClock {

    public static void main(String[] args) {
        
        // JAVA ALARM CLOCK
        
        
        // SET ALARM TIME
        
        String filePath = "/Users/prashnamshrestha/Developer/BackendLearning/JavaProgramming/Projects/AlarmClock/src/main/java/music.wav"; 
        
        GetValidInput input = new GetValidInput();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        LocalTime alarmTime = null;
        
        while (alarmTime == null) {
            try {

                String inputTime = input.getValidString("Enter an alarm time (HH:MM:SS): ");

                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm set for " + alarmTime);

            }
            catch (DateTimeParseException e) {
                System.out.println("Invalid date format!");
            }
        }
        
        ClockAlarm alarmClock = new ClockAlarm(alarmTime, filePath);
        
        Thread alarmThread = new Thread(alarmClock);
        
        alarmThread.start();
       

    }
}
