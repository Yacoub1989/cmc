package com.example.cmc.service;

import com.example.cmc.dto.BedDashboardDto;
import com.example.cmc.model.Bed;
import com.example.cmc.model.Patient;
import com.example.cmc.repository.BedAssignmentRepository;
import com.example.cmc.repository.BedRepository;
import com.example.cmc.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BedService {

    @Autowired
    private  BedRepository bedRepo;
    @Autowired
    private  BedAssignmentRepository assignRepo;

    public List<BedDashboardDto> dashboard() {
        List<Bed> beds = bedRepo.findAll();

        return beds.stream().map(b -> {
            BedDashboardDto dto = BedDashboardDto.builder()
                    .id(b.getId())
                    .code(b.getCode())
                    .service(b.getService())
                    .status(b.getStatus())
                    .build();

            if (b.getStatus() == Bed.BedStatus.OCCUPE) {
                assignRepo.findActiveByBedId(b.getId()).ifPresent(ba -> {
                    dto.admissionId = ba.getAdmission().getId();
                    dto.dateSortieEstimee = ba.getDateSortieEstimee();
                    dto.patientNom = ba.getAdmission().getPatient().getNom();
                    dto.patientPrenom = ba.getAdmission().getPatient().getPrenom();
                });
            }
            return dto;
        }).toList();
    }
}
