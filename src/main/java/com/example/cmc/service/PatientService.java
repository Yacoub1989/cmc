package com.example.cmc.service;

import com.example.cmc.model.*;
import com.example.cmc.dto.*;
import com.example.cmc.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    @Autowired
    private  PatientRepository repo;

    public List<PatientDto> list() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    public PatientDto get(Long id) {
        return repo.findById(id).map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Transactional
    public PatientDto create(PatientDto dto) {
        if (dto.nni == null || dto.nni.isBlank()) throw new RuntimeException("NNI required");
        if (repo.findByNni(dto.nni).isPresent()) throw new RuntimeException("NNI already exists");

        Patient p = new Patient();
        p.setNni(dto.nni.trim());
        p.setTypeIdentite(dto.typeIdentite);
        p.setNom(dto.nom);
        p.setPrenom(dto.prenom);
        p.setDateNaissance(dto.dateNaissance);
        p.setTelephone(dto.telephone);

        p.setCodePatient(generateCodePatient());

        return toDto(repo.save(p));
    }

    @Transactional
    public PatientDto update(Long id, PatientDto dto) {
        Patient p = repo.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));

        // NNI change optionnel (si tu veux bloquer, supprime cette partie)
        if (dto.nni != null && !dto.nni.isBlank() && !dto.nni.equals(p.getNni())) {
            if (repo.findByNni(dto.nni).isPresent()) throw new RuntimeException("NNI already exists");
            p.setNni(dto.nni.trim());
        }

        if (dto.typeIdentite != null) p.setTypeIdentite(dto.typeIdentite);
        if (dto.nom != null) p.setNom(dto.nom);
        if (dto.prenom != null) p.setPrenom(dto.prenom);
        p.setDateNaissance(dto.dateNaissance);
        p.setTelephone(dto.telephone);

        return toDto(p);
    }

    private String generateCodePatient() {
        // Simple: CMC-2026-XXXXXX
        String year = String.valueOf(Year.now().getValue());
        for (int i = 1; i <= 50; i++) {
            String code = "CMC-" + year + "-" + String.format("%06d", (int)(Math.random()*999999));
            if (!repo.existsByCodePatient(code)) return code;
        }
        // fallback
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
                .build();
    }
}

