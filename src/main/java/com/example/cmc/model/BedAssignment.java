package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bed_assignment", indexes = {
        @Index(name = "idx_assign_bed", columnList = "bed_id"),
        @Index(name = "idx_assign_adm", columnList = "admission_id"),
        @Index(name = "idx_assign_active", columnList = "dateFin")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BedAssignment {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "bed_id", nullable = false)
    private Bed bed;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "admission_id", nullable = false)
    private Admission admission;

    private LocalDateTime dateDebut;
    private LocalDateTime dateFin; // null = assignment actif

    private LocalDateTime dateSortieEstimee;
}
