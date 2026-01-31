package com.example.cmc.repository;

import com.example.cmc.model.LabOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabOrderItemRepository extends JpaRepository<LabOrderItem, Long> {
    List<LabOrderItem> findByOrderId(Long orderId);
    void deleteByOrderId(Long orderId);

  //  List<LabOrderItem> findByOrderId(Long orderId);
}
