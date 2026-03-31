package com.unimatch.backend.controller;

import com.unimatch.backend.domain.StudentVerification;
import com.unimatch.backend.dto.StudentVerificationRequest;
import com.unimatch.backend.service.StudentVerificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/verifications")
public class StudentVerificationController {

    private final StudentVerificationService studentVerificationService;

    public StudentVerificationController(StudentVerificationService studentVerificationService) {
        this.studentVerificationService = studentVerificationService;
    }

    @PostMapping("/request")
    public StudentVerification requestVerification(@RequestBody StudentVerificationRequest request) {
        return studentVerificationService.requestVerification(request);
    }

    @GetMapping
    public List<StudentVerification> getAllVerifications() {
        return studentVerificationService.getAllVerifications();
    }
}