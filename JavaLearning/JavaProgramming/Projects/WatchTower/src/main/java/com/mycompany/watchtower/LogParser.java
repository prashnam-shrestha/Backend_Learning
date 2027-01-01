package com.mycompany.watchtower;

import java.time.*;
import java.time.format.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class LogParser {

    static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Log parse(String line, char seperatedBy) throws MalformedLogException {

        int size = line.length();
        int left = 0;
        int count = 0;

        String dateTime = null;
        String IP = null;
        String user = null;

        boolean success = false;

        // Extract the first three fields
        for (int i = 0; i < size; i++) {

            String value = null;

            if (line.charAt(i) == seperatedBy) {
                value = line.substring(left, i).toLowerCase().trim();
                left = i + 1;
            }

            if (value != null) {
                switch (count) {
                    case 0 -> dateTime = value;
                    case 1 -> IP = value;
                    case 2 -> user = value;
                }

                count++;
            }
        }

        // Validate the number of fields
        if (count != 3) {
            throw new MalformedLogException("Incorrect number of fields");
        }

        // Extract and validate login status
        String value = line.substring(left).toLowerCase().trim();

        if (value.equals("success")) {
            success = true;
        } else if (value.equals("failed")) {
            success = false;
        } else {
            throw new MalformedLogException("Invalid status");
        }

        // Validate date and time
        LocalDateTime actualDateTime;

        try {
            actualDateTime = LocalDateTime.parse(dateTime, formatter);
        } catch (DateTimeParseException e) {
            throw new MalformedLogException("Invalid date and time");
        }

        // Validate IP address
        String[] parts = IP.split("\\.", -1);

        int sizeParts = parts.length;

        if (sizeParts != 4) {
            throw new MalformedLogException("Invalid IP address");
        }

        for (int i = 0; i < sizeParts; i++) {

            int number;

            try {
                number = Integer.parseInt(parts[i]);
            } catch (NumberFormatException e) {
                throw new MalformedLogException("Invalid IP address");
            }

            if (number < 0 || number > 255) {
                throw new MalformedLogException("Invalid IP address");
            }
        }

        // Validate username
        if (user.isEmpty()) {
            throw new MalformedLogException("Invalid user");
        }

        // Return the validated log
        return new Log(actualDateTime, IP, user, success);
    }
    
    
    
    public HashMap<String, IPaddress> parseData(ArrayList<Log> logs) {
        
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
}