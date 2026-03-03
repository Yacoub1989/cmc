package com.example.cmc.service;

import com.example.cmc.model.*;
import com.example.cmc.dto.*;
import com.example.cmc.repository.AdmissionRepository;
import com.example.cmc.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PatientService {

    @Autowired
    private  PatientRepository repo;
    @Autowired
    private AdmissionRepository admissionRepository;

    public List<PatientDto> list() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    public PatientDto get(Long id) {
        return repo.findById(id).map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Transactional
    public PatientDto create(PatientDto dto) {
        if (dto.getNni() == null || dto.getNni().isBlank()) throw new RuntimeException("NNI required");
        if (repo.findByNni(dto.getNni().trim()).isPresent()) throw new RuntimeException("NNI already exists");

        Patient p = new Patient();
        p.setNni(dto.getNni().trim());
        p.setTypeIdentite(dto.getTypeIdentite());
        p.setNom(dto.getNom());
        p.setPrenom(dto.getPrenom());
        p.setDateNaissance(dto.getDateNaissance());
        p.setTelephone(dto.getTelephone());

        p.setCodePatient(generateCodePatient());
        p.setTypePatient(dto.getTypePatient());

        Patient pp = repo.save(p);

        if(Objects.nonNull(dto.getTypePatient())&&(dto.getTypePatient()==TypePatient.EXTERNE)){
            Admission a = new Admission();
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            a.setPatient(p);
            a.setMotif("PATIENT EXTERNE");
            a.setDateEntree(LocalDateTime.now());
            admissionRepository.save(a);
        }
        return toDto(pp);
    }

    @Transactional
    public PatientDto update(Long id, PatientDto dto) {
        Patient p = repo.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));

        if (dto.getNni() != null && !dto.getNni().isBlank() && !dto.getNni().equals(p.getNni())) {
            if (repo.findByNni(dto.getNni().trim()).isPresent()) throw new RuntimeException("NNI already exists");
            p.setNni(dto.getNni().trim());
        }

        if (dto.getTypeIdentite() != null) p.setTypeIdentite(dto.getTypeIdentite());
        if (dto.getNom() != null) p.setNom(dto.getNom());
        if (dto.getPrenom() != null) p.setPrenom(dto.getPrenom());
        p.setDateNaissance(dto.getDateNaissance());
        p.setTelephone(dto.getTelephone());

        return toDto(p);
    }

    private String generateCodePatient() {
        String year = String.valueOf(Year.now().getValue());
        for (int i = 1; i <= 50; i++) {
            String code = "CMC-" + year + "-" + String.format("%06d", (int) (Math.random() * 999999));
            if (!repo.existsByCodePatient(code)) return code;
        }
        return "CMC-" + year + "-" + System.currentTimeMillis();
    }

    private PatientDto toDto(Patient p) {
        return PatientDto.builder()
                .id(p.getId())
                .nni(p.getNni())
                .typeIdentite(p.getTypeIdentite())
                .codePatient(p.getCodePatient())
                .nom(p.getNom())
                .prenom(p.getPrenom())
                .dateNaissance(p.getDateNaissance())
                .telephone(p.getTelephone())
                .typePatient(p.getTypePatient())
                .build();
    }
}
