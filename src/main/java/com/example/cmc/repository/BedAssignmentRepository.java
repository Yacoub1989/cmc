package com.example.cmc.repository;


import com.example.cmc.model.BedAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BedAssignmentRepository extends JpaRepository<BedAssignment, Long> {

    @Query("""
        select ba from BedAssignment ba
        join fetch ba.admission a
        join fetch a.patient p
        where ba.bed.id = :bedId and ba.dateFin is null
    """)
    Optional<BedAssignment> findActiveByBedId(Long bedId);
}
