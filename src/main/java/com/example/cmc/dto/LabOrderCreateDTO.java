package com.example.cmc.dto;

import lombok.Data;

import java.util.List;

@Data
public class LabOrderCreateDTO {
    private Long admissionId;
    private List<String> params;
}
