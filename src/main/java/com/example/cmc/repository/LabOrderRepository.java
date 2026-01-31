package com.example.cmc.repository;

import com.example.cmc.model.LabOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabOrderRepository extends JpaRepository<LabOrder, Long> {
    List<LabOrder> findByStatus(String status);
    List<LabOrder> findByAdmissionId(Long admissionId);

    List<LabOrder> findByAdmissionIdOrderByCreatedAtDesc(Long admissionId);
    List<LabOrder> findByStatusOrderByCreatedAtDesc(String status);
}