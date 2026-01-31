package com.example.cmc.model.labo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="lab_result_item",
        uniqueConstraints = @UniqueConstraint(columnNames = {"order_id","param_code"}))
@Getter
@Setter
public class LabResultItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="order_id", nullable=false)
    private Long orderId;

    @Column(name="param_code", nullable=false)
    private String paramCode;

    private Double value;
}
