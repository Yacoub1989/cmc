package com.example.cmc.repository;

import com.example.cmc.model.labo.LabResultItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LabResultItemRepository extends JpaRepository<LabResultItem, Long> {
    List<LabResultItem> findByOrderId(Long orderId);
    Optional<LabResultItem> findByOrderIdAndParamCode(Long orderId, String paramCode);
}
