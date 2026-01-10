package com.example.cmc.controller;

import com.example.cmc.dto.PatientDto;
import com.example.cmc.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PatientController {

    @Autowired
    private  PatientService service;

    @GetMapping
    public List<PatientDto> list() { return service.list(); }

    @GetMapping("/{id}")
    public PatientDto get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public PatientDto create(@RequestBody PatientDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public PatientDto update(@PathVariable Long id, @RequestBody PatientDto dto) { return service.update(id, dto); }

    // Optionnel pour Angular (bouton vérifier NNI)
    @GetMapping("/verify-nni")
    public Map<String, Object> verifyNni(@RequestParam String nni) {
        // TODO: appeler API ANRPTS ici
        return Map.of("ok", true, "message", "NNI reçu: " + nni);
    }
}





