package com.enterprise.attendance.controller;

import com.enterprise.attendance.service.CsvImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@CrossOrigin(origins = "*") // Allows your frontend to call this API
public class AdminController {

    @Autowired
    private CsvImportService csvImportService;

    @PostMapping("/upload-students")
    public ResponseEntity<?> uploadStudentsCsv(@RequestParam("file") MultipartFile file) {
        String result = csvImportService.processStudentCsv(file);

        if (result.startsWith("SUCCESS")) {
            return ResponseEntity.ok(Map.of("status", "success", "message", result));
        } else {
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", result));
        }
    }
}