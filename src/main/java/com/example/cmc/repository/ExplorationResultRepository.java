package com.example.cmc.repository;

import com.example.cmc.model.ExplorationResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExplorationResultRepository extends JpaRepository<ExplorationResult, Long> {
    Optional<ExplorationResult> findByRequestId(Long requestId);
}
