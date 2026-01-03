package com.example.cmc.repository;

import com.example.cmc.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByNni(String nni);
    boolean existsByNni(String nni);
    boolean existsByCodePatient(String codePatient);
}
