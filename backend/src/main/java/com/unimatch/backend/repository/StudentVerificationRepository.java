package com.unimatch.backend.repository;

import com.unimatch.backend.domain.StudentVerification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentVerificationRepository extends JpaRepository<StudentVerification, Long> {
}