/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.alarmclock;

/**
 *
 * @author prashnamshrestha
 */
import java.time.*;
import java.io.*;
import javax.sound.sampled.*;
import java.time.format.DateTimeFormatter;

public class ClockAlarm implements Runnable  {
    private GetValidInput input = new GetValidInput();
    private final LocalTime time;
    private final String filePath;
    
    ClockAlarm(LocalTime time, String filePath) {
        this.time = time;
        this.filePath = filePath;
    }
    @Override
    public void run() {
        
        while (LocalTime.now().isBefore(this.time)) {
            try {
                
                Thread.sleep(1000);
                int hours = LocalTime.now().getHour();
                int minutes = LocalTime.now().getMinute();
                int seconds = LocalTime.now().getSecond();
                
                System.out.printf("\r%02d:%02d:%02d", hours, minutes, seconds);
            }
            catch (InterruptedException e) {
                System.out.println("Thread interupted!");
            }
            
        }
        
        playSound(filePath);
        
        

        
    }
    
    private void playSound(String filePath) {
        
        File audioFile = new File(filePath);
        

        
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            
            boolean stop = false;
            
            System.out.println();
            while (!stop) {
                System.out.println("* ALARM NOISES *!");
                stop = input.getValidBoolean("Stop alarm? (y/n): ");
            }
            
            clip.close();
            
        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("Audio file format not supported!");
        }
        catch (LineUnavailableException e) {
            System.out.println("Line unavailable");
        }
        catch(IOException e) {
            System.out.println("Error reading audio file!");
        }
        
    }
}
