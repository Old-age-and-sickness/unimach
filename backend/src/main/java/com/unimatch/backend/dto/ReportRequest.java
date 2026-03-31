package com.unimatch.backend.dto;

public class ReportRequest {

    private Long reportedUserId;
    private String reason;
    private String detail;

    public ReportRequest() {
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

    public void setReportedUserId(Long reportedUserId) {
        this.reportedUserId = reportedUserId;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}