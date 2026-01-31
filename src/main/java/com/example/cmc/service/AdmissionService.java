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
        System.out.println("voir bodyy1......  "+dto.getMotif());
        System.out.println("voir bodyy2......  "+dto.getDecision());

        Patient p = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Admission a = new Admission();
        a.setPatient(p);
        a.setMotif(dto.getMotif());
        a.setLit(dto.getLit());
        a.setDateEntree(dto.getDateEntree());
        a.setHistoireMaladie(dto.getHistoireMaladie());
        a.setTa(dto.getTa());
        a.setFc(dto.getFc());
        a.setFr(dto.getFr());
        a.setSpo2(dto.getSpo2());
        if (dto.getFacteursRisque() != null) {
            a.getFacteursRisque().addAll(dto.getFacteursRisque());
        }
    //    a.setFacteursRisque(dto.getFacteursRisque());
        a.setCardiovasculaire(dto.getCardiovasculaire());
        a.setExamengeneral(dto.getExamengeneral());
        a.setCardiogramme(dto.getCardiogramme());
        a.setConclusion(dto.getConclusion());
        a.setDecision(dto.getDecision());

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

        if (dto.getMotif() != null) {a.setMotif(dto.getMotif());}
        a.setDateEntree(dto.getDateEntree());
        a.setHistoireMaladie(dto.getHistoireMaladie());
        a.setTa(dto.getTa());
        a.setFc(dto.getFc());
        a.setFr(dto.getFr());
        a.setSpo2(dto.getSpo2());
        a.setFacteursRisque(dto.getFacteursRisque());
        a.setCardiovasculaire(dto.getCardiovasculaire());
        a.setExamengeneral(dto.getExamengeneral());
        a.setCardiogramme(dto.getCardiogramme());
        a.setConclusion(dto.getConclusion());
        a.setDecision(dto.getDecision());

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
                .spo2(a.getSpo2())
                .ta(a.getTa())
                .fc(a.getFc())
                .fr(a.getFr())
                .facteursRisque(a.getFacteursRisque())
                .cardiovasculaire(a.getCardiovasculaire())
                .examengeneral(a.getExamengeneral())
                .cardiogramme(a.getCardiogramme())
                .conclusion(a.getConclusion())
                .decision(a.getDecision())
                .build();
    }

    public void createLabo(Long id) {
        Admission a = admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admission not found"));

        a.setLabRequested(true);
        a.setLabStatus("PENDING");
        admissionRepository.save(a);
    }
}
