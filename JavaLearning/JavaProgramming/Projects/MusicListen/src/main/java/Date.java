/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author prashnamshrestha
 */
import java.time.*;
import java.time.format.*;

public class Date {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        
        Instant instant = Instant.now();
        
        
        System.out.println(date);
        System.out.println(time);
        System.out.println(dateTime);
        System.out.println(instant);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyy");
        
        System.out.println(date.format(formatter));
        
    }
    
}
