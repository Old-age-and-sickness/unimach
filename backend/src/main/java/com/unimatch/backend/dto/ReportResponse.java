package com.unimatch.backend.dto;

import java.time.LocalDateTime;

public class ReportResponse {

    private Long reportId;
    private Long reporterUserId;
    private Long reportedUserId;
    private String reason;
    private String detail;
    private LocalDateTime createdAt;

    public ReportResponse() {
    }

    public ReportResponse(Long reportId, Long reporterUserId, Long reportedUserId,
                          String reason, String detail, LocalDateTime createdAt) {
        this.reportId = reportId;
        this.reporterUserId = reporterUserId;
        this.reportedUserId = reportedUserId;
        this.reason = reason;
        this.detail = detail;
        this.createdAt = createdAt;
    }

    public Long getReportId() {
        return reportId;
    }

    public Long getReporterUserId() {
        return reporterUserId;
    }

    public Long getReportedUserId() {
        return reportedUserId;
    }

    public String getReason() {
        return reason;
    }

    public String getDetail() {
        return detail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public void setReporterUserId(Long reporterUserId) {
        this.reporterUserId = reporterUserId;
    }

    public void setReportedUserId(Long reportedUserId) {
        this.reportedUserId = reportedUserId;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}