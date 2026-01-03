package com.example.cmc.controller;

import com.example.cmc.dto.PatientDto;
import com.example.cmc.model.Patient;
import com.example.cmc.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "http://localhost:4200")
public class PatientController {

    @Autowired
    PatientService patientService;

    @GetMapping
    public List<Patient> list() { return patientService.list(); }

    @GetMapping("/{id}")
    public Patient get(@PathVariable Long id) { return patientService.get(id); }

    @GetMapping("/by-nni/{nni}")
    public Patient getByNni(@PathVariable String nni) { return patientService.getByNni(nni); }

    @PostMapping
    public Patient create(@RequestBody Patient p) { return patientService.create(p); }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient p) { return patientService.update(id, p); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { patientService.delete(id); }
}

