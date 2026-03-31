package com.unimatch.backend.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "student_verifications")
public class StudentVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, length = 255)
    private String studentCardImageUrl;

    @Column(nullable = false, length = 255)
    private String selfieImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VerificationStatus status;

    public StudentVerification() {
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getStudentCardImageUrl() {
        return studentCardImageUrl;
    }

    public String getSelfieImageUrl() {
        return selfieImageUrl;
    }

    public VerificationStatus getStatus() {
        return status;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setStudentCardImageUrl(String studentCardImageUrl) {
        this.studentCardImageUrl = studentCardImageUrl;
    }

    public void setSelfieImageUrl(String selfieImageUrl) {
        this.selfieImageUrl = selfieImageUrl;
    }

    public void setStatus(VerificationStatus status) {
        this.status = status;
    }
}