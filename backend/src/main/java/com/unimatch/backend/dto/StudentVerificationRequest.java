package com.unimatch.backend.dto;

public class StudentVerificationRequest {

    private Long userId;
    private String studentCardImageUrl;
    private String selfieImageUrl;

    public StudentVerificationRequest() {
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

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setStudentCardImageUrl(String studentCardImageUrl) {
        this.studentCardImageUrl = studentCardImageUrl;
    }

    public void setSelfieImageUrl(String selfieImageUrl) {
        this.selfieImageUrl = selfieImageUrl;
    }
}