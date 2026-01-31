package com.example.cmc.dto;

import lombok.Data;

import java.util.Map;

@Data
public class LabResultSaveDTO {
    private Long orderId;
    private Map<String, Double> values; // {"GLYCEMIE": 1.2, "UREE": 0.3}
}