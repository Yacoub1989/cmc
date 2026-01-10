package com.example.cmc.dto.labo;

public class LabDtos {

    public static class CreateLabRequest {
        public Long patientId;
        public Long admissionId;
        public String tests; // ex: "NFS, Troponine, CRP"
    }

    public static class UpdateLabResult {
        public String resultText;
        public String resultValuesJson; // optionnel
    }
}
