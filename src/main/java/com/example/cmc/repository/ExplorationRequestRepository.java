package com.example.cmc.repository;

import com.example.cmc.model.ExplorationRequest;
import com.example.cmc.dto.ExplorationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExplorationRequestRepository extends JpaRepository<ExplorationRequest, Long> {
    List<ExplorationRequest> findByStatusOrderByCreatedAtDesc(ExplorationStatus status);
    List<ExplorationRequest> findAllByOrderByCreatedAtDesc();
    List<ExplorationRequest> findByAdmissionIdOrderByCreatedAtDesc(Long admissionId);

}
