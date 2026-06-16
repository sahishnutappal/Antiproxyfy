package com.enterprise.attendance.service;

import com.enterprise.attendance.model.Student;
import com.enterprise.attendance.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvImportService {

    @Autowired
    private StudentRepository studentRepository;

    public String processStudentCsv(MultipartFile file) {
        if (file.isEmpty()) {
            return "ERROR: File is empty.";
        }

        List<Student> studentsToSave = new ArrayList<>();
        int duplicateCount = 0;
        int successCount = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Skip the header row
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                // Expected CSV format: Name,RollNumber,PhoneNumber
                String[] data = line.split(",");
                if (data.length < 3) continue; // Skip malformed rows

                String name = data[0].trim();
                String rollNumber = data[1].trim();
                String phoneNumber = data[2].trim();

                // Check if student already exists to prevent database errors
                if (studentRepository.findByRollNumber(rollNumber).isPresent()) {
                    duplicateCount++;
                } else {
                    Student student = new Student();
                    student.setName(name);
                    student.setRollNumber(rollNumber);
                    student.setPhoneNumber(phoneNumber);
                    studentsToSave.add(student);
                    successCount++;
                }
            }

            // Save all new students to the database in one batch
            studentRepository.saveAll(studentsToSave);
            
            return String.format("SUCCESS: Imported %d new students. Skipped %d duplicates.", successCount, duplicateCount);

        } catch (Exception e) {
            return "ERROR: Failed to process CSV file. " + e.getMessage();
        }
    }
}