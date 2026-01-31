package com.example.cmc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class LabQueueItemDTO {
    private Long admissionId;
    private String patientName;
    private String service;
    private String labStatus;   // PENDING / DONE
    private LocalDateTime createdAt;
}
