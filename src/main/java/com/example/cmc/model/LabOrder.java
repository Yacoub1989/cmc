package com.example.cmc.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="lab_order")
@Getter
@Setter
public class LabOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long admissionId;

    @Column(nullable=false)
    private String status = "PENDING"; // PENDING | DONE

    private LocalDateTime createdAt = LocalDateTime.now();
}
