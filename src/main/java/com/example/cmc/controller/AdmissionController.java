package com.example.cmc.controller;

import com.example.cmc.dto.AdmissionDto;
import com.example.cmc.model.Admission;
import com.example.cmc.repository.AdmissionRepository;
import com.example.cmc.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admissions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdmissionController {

    @Autowired
    private  AdmissionService service;

    @Autowired
    private AdmissionRepository admissionRepository;

    @GetMapping
    public List<AdmissionDto> list() { return service.list(); }

    @GetMapping("/{id}")
    public AdmissionDto get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public AdmissionDto create(@RequestBody AdmissionDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public AdmissionDto update(@PathVariable Long id, @RequestBody AdmissionDto dto) { return service.update(id, dto); }

    @PostMapping("/{id}/request-lab")
    public ResponseEntity<?> requestLab(@PathVariable Long id) {
        service.createLabo(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/lab-state")
    public ResponseEntity<?> labState(@PathVariable Long id) {
        Admission a = admissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admission not found"));

        return ResponseEntity.ok(Map.of(
                "labRequested", Boolean.TRUE.equals(a.getLabRequested()),
                "labStatus", a.getLabStatus() == null ? "NONE" : a.getLabStatus()
        ));
    }

}
