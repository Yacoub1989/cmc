package com.example.cmc.service.labo;

import com.example.cmc.dto.labo.LabDtos;
import com.example.cmc.model.labo.LabRequest;
import com.example.cmc.model.labo.LabStatus;
import com.example.cmc.repository.labo.LabRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabRequestService {

    private final LabRequestRepository repo;

    public LabRequestService(LabRequestRepository repo) {
        this.repo = repo;
    }

    public LabRequest create(LabDtos.CreateLabRequest req, String doctorUsername) {
        if (req.patientId == null || req.patientId <= 0) throw new IllegalArgumentException("patientId required");
        if (req.tests == null || req.tests.trim().isEmpty()) throw new IllegalArgumentException("tests required");

        LabRequest r = new LabRequest();
        r.setPatientId(req.patientId);
        r.setAdmissionId(req.admissionId);
        r.setRequestedBy(doctorUsername);
        r.setTests(req.tests.trim());
        r.setStatus(LabStatus.PENDING);

        return repo.save(r);
    }

    public LabRequest get(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("LabRequest not found"));
    }

    public List<LabRequest> listAll(String status) {
        if (status == null || status.isBlank()) {
            return repo.findAll(); // si tu veux, remplace par findAll(Sort)
        }
        LabStatus st = LabStatus.valueOf(status);
        return repo.findByStatusOrderByCreatedAtDesc(st);
    }

    public List<LabRequest> listMine(String username) {
        return repo.findByRequestedByOrderByCreatedAtDesc(username);
    }

    public LabRequest start(Long id) {
        LabRequest r = get(id);
        if (r.getStatus() == LabStatus.DONE || r.getStatus() == LabStatus.CANCELED) {
            throw new IllegalStateException("Cannot start DONE/CANCELED request");
        }
        r.setStatus(LabStatus.IN_PROGRESS);
        return repo.save(r);
    }

    public LabRequest done(Long id, LabDtos.UpdateLabResult body) {
        LabRequest r = get(id);
        r.setResultText(body == null ? null : body.resultText);
        r.setResultValuesJson(body == null ? null : body.resultValuesJson);
        r.setStatus(LabStatus.DONE);
        return repo.save(r);
    }
}
