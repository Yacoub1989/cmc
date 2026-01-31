package com.example.cmc.repository;

import com.example.cmc.model.LabResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LabResultRepository extends JpaRepository<LabResult, Long> {
    Optional<LabResult> findByAdmissionId(Long admissionId);
}

