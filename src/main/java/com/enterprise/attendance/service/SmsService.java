package com.enterprise.attendance.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class SmsService {
    @Async
    public void sendAttendanceSms(String phoneNumber, String studentName, String sessionName) {
        System.out.println("=========================================");
        System.out.println("ASYNC SMS TRIGGERED");
        System.out.println("To: " + phoneNumber);
        System.out.println("Message: Hello " + studentName + ", attendance for " + sessionName + " confirmed.");
        System.out.println("=========================================");
    }
}