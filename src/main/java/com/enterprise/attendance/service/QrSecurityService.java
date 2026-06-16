package com.enterprise.attendance.service;

import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
public class QrSecurityService {

    public String generateStudentPayload(String rollNumber) {
        long currentTimestamp = Instant.now().getEpochSecond();
        String signature = "student-secret-hash"; 
        return rollNumber + ":" + currentTimestamp + ":" + signature;
    }

    public String validateAndExtractStudent(String payload) {
        if (payload == null || !payload.contains(":")) return null;
        
        String[] parts = payload.split(":");
        if (parts.length != 3) return null;

        try {
            long timestamp = Long.parseLong(parts[1]);
            long currentTimestamp = Instant.now().getEpochSecond();
            
            // Rejects QR codes older than 15 seconds (prevents cheating)
            if (currentTimestamp - timestamp > 15) return null; 
            
            return parts[0]; // Return the roll number
        } catch (NumberFormatException e) {
            return null;
        }
    }
}