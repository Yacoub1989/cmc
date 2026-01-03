package com.example.cmc.service;


import com.example.cmc.model.Admission;
import com.example.cmc.model.Patient;
import com.example.cmc.repository.AdmissionRepository;
import com.example.cmc.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdmissionService {

    @Autowired
    private AdmissionRepository admissionRepo;
    @Autowired
    private PatientRepository patientRepo;


    public List<Admission> list() { return admissionRepo.findAll(); }

    public List<Admission> listByPatient(Long patientId) {
        return admissionRepo.findByPatientIdOrderByDateAdmissionDesc(patientId);
    }

    public Admission get(Long id) {
        return admissionRepo.findById(id).orElseThrow(() -> new RuntimeException("Admission not found"));
    }

    @Transactional
    public Admission create(Long patientId, Admission a) {
        Patient p = patientRepo.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));
        a.setPatient(p);
        return admissionRepo.save(a);
    }

    @Transactional
    public Admission update(Long id, Admission changes) {
        Admission a = get(id);
        a.setDateAdmission(changes.getDateAdmission());
        a.setService(changes.getService());
        a.setMotifAdmission(changes.getMotifAdmission());
        a.setStatut(changes.getStatut());
        return a;
    }

    public void delete(Long id) { admissionRepo.deleteById(id); }
}
