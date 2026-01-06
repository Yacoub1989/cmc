package com.example.cmc.service;


import com.example.cmc.model.*;
import com.example.cmc.dto.*;
import com.example.cmc.repository.AdmissionRepository;
import com.example.cmc.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.cmc.dto.AdmissionDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdmissionService {

    @Autowired
    private  AdmissionRepository admissionRepository;
    @Autowired
    private  PatientRepository patientRepository;

    public List<AdmissionDto> list() {
        return admissionRepository.findAll().stream().map(this::toDto).toList();
    }

    public AdmissionDto get(Long id) {
        return admissionRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Admission not found"));
    }

    @Transactional
    public AdmissionDto create(AdmissionDto dto) {
        if (dto.getPatientId() == null) {
            throw new RuntimeException("patientId required");
        }

        Patient p = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Admission a = new Admission();
        a.setPatient(p);
        a.setMotif(dto.getMotif());
        a.setLit(dto.getLit());
        a.setDateEntree(dto.getDateEntree());
        a.setHistoireMaladie(dto.getHistoireMaladie());

        return toDto(admissionRepository.save(a));
    }

    @Transactional
    public AdmissionDto update(Long id, AdmissionDto dto) {
        Admission a = admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admission not found"));

        if (dto.getPatientId() != null &&
                (a.getPatient() == null || !dto.getPatientId().equals(a.getPatient().getId()))) {

            Patient p = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient not found"));
            a.setPatient(p);
        }

        if (dto.getMotif() != null) a.setMotif(dto.getMotif());
        a.setDateEntree(dto.getDateEntree());
        a.setHistoireMaladie(dto.getHistoireMaladie());

        return toDto(a);
    }

    private AdmissionDto toDto(Admission a) {
        return AdmissionDto.builder()
                .id(a.getId())
                .patientId(a.getPatient() != null ? a.getPatient().getId() : null)
                .motif(a.getMotif())
                .dateEntree(a.getDateEntree())
                .histoireMaladie(a.getHistoireMaladie())
                .patientNom(a.getPatient() != null ? a.getPatient().getPrenom()+" "+a.getPatient().getNom() : null)
                .lit(a.getLit())
                .build();
    }
}
