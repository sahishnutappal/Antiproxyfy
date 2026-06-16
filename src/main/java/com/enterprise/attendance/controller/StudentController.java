package com.enterprise.attendance.controller;

import com.enterprise.attendance.model.Student;
import com.enterprise.attendance.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/enroll")
    public ResponseEntity<?> enrollStudent(@RequestBody Student newStudent) {
        // 1. Check if the roll number is already in the database
        if (studentRepository.findByRollNumber(newStudent.getRollNumber()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of(
                "status", "error", 
                "message", "Roll Number " + newStudent.getRollNumber() + " already exists!"
            ));
        }

        // 2. Save the new student to the database
        try {
            studentRepository.save(newStudent);
            return ResponseEntity.ok(Map.of(
                "status", "success", 
                "message", newStudent.getName() + " has been successfully enrolled!"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                "status", "error", 
                "message", "Failed to enroll student. Database error."
            ));
        }
    }
}