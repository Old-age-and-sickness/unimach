package com.unimatch.backend.controller;

import com.unimatch.backend.dto.ReportRequest;
import com.unimatch.backend.dto.ReportResponse;
import com.unimatch.backend.exception.UnauthorizedException;
import com.unimatch.backend.service.ReportService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/me")
    public ReportResponse createReport(@RequestBody ReportRequest request,
                                       HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;

        return reportService.createReport(
                userId,
                request.getReportedUserId(),
                request.getReason(),
                request.getDetail()
        );
    }

    @GetMapping("/me")
    public List<ReportResponse> getMyReports(HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return reportService.getMyReports(userId);
    }

    @GetMapping("/all")
    public List<ReportResponse> getAllReports() {
        return reportService.getAllReports();
    }
}