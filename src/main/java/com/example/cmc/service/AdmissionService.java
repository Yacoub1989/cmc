package com.example.cmc.service;


package com.cmc.api.service;

import com.example.cmc.model.*;
import com.example.cmc.dto.*;
import com.example.cmc.repository.AdmissionRepository;
import com.example.cmc.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdmissionService {


    @Autowired
    private  AdmissionRepository admRepo;
    @Autowired
    private  PatientRepository patientRepo;

    public List<AdmissionDto> list() {
        return admRepo.findAll().stream().map(this::toDto).toList();
    }

    public AdmissionDto get(Long id) {
        return admRepo.findById(id).map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Admission not found"));
    }

    @Transactional
    public AdmissionDto create(AdmissionDto dto) {
        if (dto.patientId == null) throw new RuntimeException("patientId required");
        Patient p = patientRepo.findById(dto.patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Admission a = new Admission();
        a.setPatient(p);
        a.setMotif(dto.motif);
        a.setDateEntree(dto.dateEntree);
        a.setHistoireMaladie(dto.histoireMaladie);

        return toDto(admRepo.save(a));
    }

    @Transactional
    public AdmissionDto update(Long id, AdmissionDto dto) {
        Admission a = admRepo.findById(id).orElseThrow(() -> new RuntimeException("Admission not found"));

        if (dto.patientId != null && (a.getPatient() == null || !dto.patientId.equals(a.getPatient().getId()))) {
            Patient p = patientRepo.findById(dto.patientId)
                    .orElseThrow(() -> new RuntimeException("Patient not found"));
            a.setPatient(p);
        }

        if (dto.motif != null) a.setMotif(dto.motif);
        a.setDateEntree(dto.dateEntree);
        a.setHistoireMaladie(dto.histoireMaladie);

        return toDto(a);
    }

    private AdmissionDto toDto(Admission a) {
        return AdmissionDto.builder()
                .id(a.getId())
                .patientId(a.getPatient() != null ? a.getPatient().getId() : null)
                .motif(a.getMotif())
                .dateEntree(a.getDateEntree())
                .histoireMaladie(a.getHistoireMaladie())
                .build();
    }
}
