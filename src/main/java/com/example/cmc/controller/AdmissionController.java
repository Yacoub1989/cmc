package com.example.cmc.controller;

import com.example.cmc.dto.AdmissionDto;
import com.example.cmc.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admissions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdmissionController {

    @Autowired
    private  AdmissionService service;

    @GetMapping
    public List<AdmissionDto> list() { return service.list(); }

    @GetMapping("/{id}")
    public AdmissionDto get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public AdmissionDto create(@RequestBody AdmissionDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public AdmissionDto update(@PathVariable Long id, @RequestBody AdmissionDto dto) { return service.update(id, dto); }
}
