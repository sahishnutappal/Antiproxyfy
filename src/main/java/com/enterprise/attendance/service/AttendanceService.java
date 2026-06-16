package com.enterprise.attendance.service;

import com.enterprise.attendance.model.*;
import com.enterprise.attendance.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AttendanceService {

    @Autowired private QrSecurityService qrSecurityService;
    @Autowired private SmsService smsService;
    @Autowired private StudentRepository studentRepository;
    @Autowired private SessionRepository sessionRepository;
    @Autowired private AttendanceRepository attendanceRepository;

    @Transactional
    public String recordAttendanceByTeacher(String scannedStudentPayload, Long sessionId) {
        
        String rollNumber = qrSecurityService.validateAndExtractStudent(scannedStudentPayload);
        if (rollNumber == null) {
            return "ERROR: Student QR Code is invalid or expired (No screenshots allowed!).";
        }

        Student student = studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() -> new RuntimeException("Student not found."));
        
        Session session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found."));

        if (!session.getIsActive()) {
            return "ERROR: Session is closed.";
        }

        if (attendanceRepository.existsBySessionAndStudent(session, student)) {
            return "ALREADY_RECORDED";
        }

        try {
            AttendanceRecord record = new AttendanceRecord();
            record.setSession(session);
            record.setStudent(student);
            attendanceRepository.save(record);

            smsService.sendAttendanceSms(student.getPhoneNumber(), student.getName(), session.getSessionName());

            return "SUCCESS:" + student.getName();

        } catch (DataIntegrityViolationException e) {
            return "ALREADY_RECORDED";
        }
    }
}