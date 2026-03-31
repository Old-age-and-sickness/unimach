package com.unimatch.backend.controller;

import com.unimatch.backend.domain.StudentVerification;
import com.unimatch.backend.service.StudentVerificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/verifications")
public class AdminVerificationController {

    private final StudentVerificationService studentVerificationService;

    public AdminVerificationController(StudentVerificationService studentVerificationService) {
        this.studentVerificationService = studentVerificationService;
    }

    @PostMapping("/{id}/approve")
    public StudentVerification approveVerification(@PathVariable Long id) {
        return studentVerificationService.approveVerification(id);
    }

    @PostMapping("/{id}/reject")
    public StudentVerification rejectVerification(@PathVariable Long id) {
        return studentVerificationService.rejectVerification(id);
    }
}