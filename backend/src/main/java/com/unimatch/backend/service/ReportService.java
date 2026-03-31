package com.unimatch.backend.service;

import com.unimatch.backend.domain.Report;
import com.unimatch.backend.dto.ReportResponse;
import com.unimatch.backend.exception.BadRequestException;
import com.unimatch.backend.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public ReportResponse createReport(Long reporterUserId, Long reportedUserId, String reason, String detail) {
        if (reporterUserId.equals(reportedUserId)) {
            throw new BadRequestException("자기 자신을 신고할 수 없습니다.");
        }

        Report report = new Report();
        report.setReporterUserId(reporterUserId);
        report.setReportedUserId(reportedUserId);
        report.setReason(reason);
        report.setDetail(detail);
        report.setCreatedAt(LocalDateTime.now());

        Report saved = reportRepository.save(report);

        return new ReportResponse(
                saved.getId(),
                saved.getReporterUserId(),
                saved.getReportedUserId(),
                saved.getReason(),
                saved.getDetail(),
                saved.getCreatedAt()
        );
    }

    public List<ReportResponse> getMyReports(Long reporterUserId) {
        List<Report> reports = reportRepository.findByReporterUserId(reporterUserId);
        List<ReportResponse> result = new ArrayList<>();

        for (Report report : reports) {
            result.add(new ReportResponse(
                    report.getId(),
                    report.getReporterUserId(),
                    report.getReportedUserId(),
                    report.getReason(),
                    report.getDetail(),
                    report.getCreatedAt()
            ));
        }

        return result;
    }

    public List<ReportResponse> getAllReports() {
        List<Report> reports = reportRepository.findAll();
        List<ReportResponse> result = new ArrayList<>();

        for (Report report : reports) {
            result.add(new ReportResponse(
                    report.getId(),
                    report.getReporterUserId(),
                    report.getReportedUserId(),
                    report.getReason(),
                    report.getDetail(),
                    report.getCreatedAt()
            ));
        }

        return result;
    }
}