package com.example.cmc.controller;


import com.example.cmc.model.Admission;
import com.example.cmc.service.AdmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admissions")
@CrossOrigin(origins = "http://localhost:4200")
public class AdmissionController {

    @Autowired
    private AdmissionService admissionService;

    @GetMapping
    public List<Admission> list() { return admissionService.list(); }

    @GetMapping("/{id}")
    public Admission get(@PathVariable Long id) { return admissionService.get(id); }

    @GetMapping("/by-patient/{patientId}")
    public List<Admission> listByPatient(@PathVariable Long patientId) {
        return admissionService.listByPatient(patientId);
    }

    @PostMapping("/patient/{patientId}")
    public Admission create(@PathVariable Long patientId, @RequestBody Admission a) {
        return admissionService.create(patientId, a);
    }

    @PutMapping("/{id}")
    public Admission update(@PathVariable Long id, @RequestBody Admission a) {
        return admissionService.update(id, a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { admissionService.delete(id); }
}
