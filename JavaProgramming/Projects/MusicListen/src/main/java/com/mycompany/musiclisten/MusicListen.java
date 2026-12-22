/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.musiclisten;

/**
 *
 * @author prashnamshrestha
 */
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.Clip;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MusicListen {

    public static void main(String[] args) {
        
        String filePath = "/Users/prashnamshrestha/Developer/BackendLearning/JavaProgramming/Projects/MusicListen/src/music.wav";
        File file = new File(filePath);
        
        try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {
           
            Scanner sc = new Scanner(System.in);
            
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            
            String response = "";
            while(!response.equals("Q")) {
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter choice: ");
                
                response = sc.nextLine().toUpperCase();
                
                switch(response) {
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid choice");
                }
            }
            
            System.out.println("No problem detected");
            sc.close();
        }
        catch (LineUnavailableException e) {
            System.out.println("Audio resource unavailable!");
        }
        catch (UnsupportedAudioFileException e) {
            System.out.println("File it not supported");
        }
        catch (IOException e) {
            System.out.println("Something went wrong!");
        }
        
        finally {
            
            System.out.println("BYE!");
        }
        
    }
}
