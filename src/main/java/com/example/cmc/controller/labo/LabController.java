package com.example.cmc.controller.labo;

import com.example.cmc.dto.labo.LabDtos;
import com.example.cmc.model.labo.LabRequest;
import com.example.cmc.service.labo.LabRequestService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab")
public class LabController {

    private final LabRequestService service;

    public LabController(LabRequestService service) {
        this.service = service;
    }

    // ✅ DOCTEUR / ADMIN : créer demande labo

    @PostMapping("/requests")
    public LabRequest create(@RequestBody LabDtos.CreateLabRequest req, Authentication auth) {
        String username = auth.getName();
        return service.create(req, username);
    }

    // ✅ DOCTEUR: voir ses demandes | LABO/ADMIN: voir file
    @GetMapping("/requests")
    public List<LabRequest> list(@RequestParam(required = false) String status,
                                 @RequestParam(required = false) Boolean mine,
                                 Authentication auth) {
        if (Boolean.TRUE.equals(mine)) return service.listMine(auth.getName());
        return service.listAll(status);
    }


    @GetMapping("/requests/{id}")
    public LabRequest get(@PathVariable Long id) {
        return service.get(id);
    }

    // ✅ LABO / ADMIN : start

    @PutMapping("/requests/{id}/start")
    public LabRequest start(@PathVariable Long id) {
        return service.start(id);
    }

    // ✅ LABO / ADMIN : done + résultats
    @PutMapping("/requests/{id}/done")
    public LabRequest done(@PathVariable Long id, @RequestBody LabDtos.UpdateLabResult body) {
        return service.done(id, body);
    }
}

