package com.example.cmc.service;

import com.example.cmc.dto.PatientDto;
import com.example.cmc.model.Patient;
import com.example.cmc.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> list() { return patientRepository.findAll(); }

    public Patient get(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public Patient getByNni(String nni) {
        return patientRepository.findByNni(nni).orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    @Transactional
    public Patient create(Patient p) {
        if (patientRepository.existsByNni(p.getNni())) throw new RuntimeException("NNI already exists");
        return patientRepository.save(p);
    }

    @Transactional
    public Patient update(Long id, Patient changes) {
        Patient p = get(id);
        p.setNom(changes.getNom());
        p.setPrenom(changes.getPrenom());
        p.setTelephone(changes.getTelephone());
        p.setDateNaissance(changes.getDateNaissance());
        p.setSexe(changes.getSexe());
        p.setTypeIdentite(changes.getTypeIdentite());
        // NNI/codePatient: à toi de décider si modifiable
        return p;
    }

    public void delete(Long id) { patientRepository.deleteById(id); }
}

