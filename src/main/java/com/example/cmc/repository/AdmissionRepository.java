package com.example.cmc.repository;

import com.example.cmc.model.Admission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdmissionRepository extends JpaRepository<Admission, Long> {
   // List<Admission> findByPatientIdOrderByDateAdmissionDesc(Long patientId);
    List<Admission> findByPatientIdOrderByDateEntreeDesc(Long patientId);


    List<Admission> findByLabRequestedTrueAndLabStatus(String labStatus);


}
