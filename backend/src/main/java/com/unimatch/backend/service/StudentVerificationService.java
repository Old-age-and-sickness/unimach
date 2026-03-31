package com.unimatch.backend.service;

import com.unimatch.backend.domain.StudentVerification;
import com.unimatch.backend.domain.User;
import com.unimatch.backend.domain.VerificationStatus;
import com.unimatch.backend.dto.StudentVerificationRequest;
import com.unimatch.backend.repository.StudentVerificationRepository;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentVerificationService {

    private final StudentVerificationRepository studentVerificationRepository;
    private final UserRepository userRepository;

    public StudentVerificationService(StudentVerificationRepository studentVerificationRepository,
                                      UserRepository userRepository) {
        this.studentVerificationRepository = studentVerificationRepository;
        this.userRepository = userRepository;
    }

    public StudentVerification requestVerification(StudentVerificationRequest request) {
        StudentVerification verification = new StudentVerification();
        verification.setUserId(request.getUserId());
        verification.setStudentCardImageUrl(request.getStudentCardImageUrl());
        verification.setSelfieImageUrl(request.getSelfieImageUrl());
        verification.setStatus(VerificationStatus.PENDING);

        return studentVerificationRepository.save(verification);
    }

    public List<StudentVerification> getAllVerifications() {
        return studentVerificationRepository.findAll();
    }

    public StudentVerification approveVerification(Long verificationId) {
        StudentVerification verification = studentVerificationRepository.findById(verificationId)
                .orElseThrow(() -> new RuntimeException("인증 요청을 찾을 수 없습니다."));

        verification.setStatus(VerificationStatus.APPROVED);
        studentVerificationRepository.save(verification);

        User user = userRepository.findById(verification.getUserId())
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다."));

        user.setVerified(true);
        userRepository.save(user);

        return verification;
    }

    public StudentVerification rejectVerification(Long verificationId) {
        StudentVerification verification = studentVerificationRepository.findById(verificationId)
                .orElseThrow(() -> new RuntimeException("인증 요청을 찾을 수 없습니다."));

        verification.setStatus(VerificationStatus.REJECTED);
        return studentVerificationRepository.save(verification);
    }
}