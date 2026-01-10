package com.example.cmc.repository.labo;

import com.example.cmc.model.labo.LabRequest;
import com.example.cmc.model.labo.LabStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LabRequestRepository extends JpaRepository<LabRequest, Long> {
    List<LabRequest> findByStatusOrderByCreatedAtDesc(LabStatus status);
    List<LabRequest> findByRequestedByOrderByCreatedAtDesc(String requestedBy);
    List<LabRequest> findByPatientIdOrderByCreatedAtDesc(Long patientId);
}
