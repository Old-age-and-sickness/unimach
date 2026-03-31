package com.unimatch.backend.repository;

import com.unimatch.backend.domain.Report;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByReporterUserId(Long reporterUserId);
}