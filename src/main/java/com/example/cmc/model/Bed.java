package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bed", indexes = {
        @Index(name = "idx_bed_status", columnList = "status"),
        @Index(name = "idx_bed_code", columnList = "code", unique = true)
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Bed {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30, unique = true)
    private String code;

    @Column(length = 60)
    private String service;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BedStatus status;

    public enum BedStatus { DISPONIBLE, OCCUPE, RESERVE, HORS_SERVICE }
}
