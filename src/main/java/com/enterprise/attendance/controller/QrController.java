package com.enterprise.attendance.controller;

import com.enterprise.attendance.dto.TeacherScanRequest;
import com.enterprise.attendance.service.AttendanceService;
import com.enterprise.attendance.service.QrSecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/attendance")
public class QrController {

    @Autowired private QrSecurityService qrSecurityService;
    @Autowired private AttendanceService attendanceService;

    @GetMapping("/student-qr")
    public ResponseEntity<?> getStudentQr(@RequestParam String rollNumber) {
        String payload = qrSecurityService.generateStudentPayload(rollNumber);
        return ResponseEntity.ok(Map.of("payload", payload));
    }

    @PostMapping("/teacher-scan")
    public ResponseEntity<?> teacherScan(@RequestBody TeacherScanRequest request) {
        try {
            String result = attendanceService.recordAttendanceByTeacher(request.getStudentPayload(), request.getSessionId());
            
            if (result.startsWith("SUCCESS")) {
                String studentName = result.split(":")[1];
                return ResponseEntity.ok(Map.of("status", "success", "message", studentName + " marked present!"));
            } else {
                return ResponseEntity.badRequest().body(Map.of("status", "error", "message", result));
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("status", "error", "message", e.getMessage()));
        }
    }
}