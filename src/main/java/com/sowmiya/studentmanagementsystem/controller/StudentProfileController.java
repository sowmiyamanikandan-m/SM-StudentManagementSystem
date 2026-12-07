
package com.sowmiya.studentmanagementsystem.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sowmiya.studentmanagementsystem.entity.Student;
import com.sowmiya.studentmanagementsystem.repository.StudentRepository;

@RestController
@RequestMapping("/api/student")
public class StudentProfileController {

    private final StudentRepository studentRepository;

    public StudentProfileController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<Map<String, Object>> getStudentProfile(
            Authentication authentication) {

        String registrationNumber = authentication.getName();

        Student student = studentRepository
                .findByStudentRegNo(registrationNumber)
                .orElseThrow(() ->
                    new RuntimeException("Student profile not found"));

        Map<String, Object> profile = new LinkedHashMap<>();

        profile.put("studentRegNo", student.getStudentRegNo());
        profile.put("studentName", student.getStudentName());
        profile.put("email", student.getEmail());
        profile.put("department", student.getDepartment());
        profile.put("cgpa", student.getCgpa());

        return ResponseEntity.ok(profile);
    }
}
