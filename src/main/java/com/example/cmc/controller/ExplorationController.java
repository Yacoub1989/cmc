package com.example.cmc.controller;

import com.example.cmc.dto.*;
import com.example.cmc.service.ExplorationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/explorations")
public class ExplorationController {

    @Autowired
    private  ExplorationService service;

    // Docteur: créer une demande
    @PostMapping("/requests")
    public ExplorationRequestDto create(@RequestBody ExplorationRequestDto dto) {
        return service.createRequest(dto);
    }

    // Agent: lister (dashboard)
    @GetMapping("/requests")
    public List<ExplorationRequestDto> list(@RequestParam(value = "status", required = false) String status) {
        return service.list(status);
    }

    // Agent: détail
    @GetMapping("/requests/{id}")
    public ExplorationRequestDto get(@PathVariable Long id) {
        return service.getRequest(id);
    }

    // Agent: save résultat (texte + vidéo)
    @PostMapping(value = "/requests/{id}/result", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ExplorationResultDto saveResult(
            @PathVariable Long id,
            @RequestParam("resultText") String resultText,
            @RequestPart(value = "video", required = false) MultipartFile video
    ) throws IOException {
        System.out.println("Videoo name = " + video.getOriginalFilename());
        System.out.println("Videoo size = " + video.getSize()); // 👈 CRUCIAL
        ExplorationResultDto explorationResultDto =service.saveResult(id, resultText, video);

        System.out.println("explorationResultDtoVideoUrl = -- " + explorationResultDto.getVideoUrl()); // 👈 CRUCIAL
        return explorationResultDto;
    }

    // Agent: update status
    @PutMapping("/requests/{id}/status")
    public void updateStatus(@PathVariable Long id, @RequestBody UpdateStatusDto dto) {
        service.updateStatus(id, dto.getStatus());
    }

    @GetMapping("/requests/by-admission/{admissionId}")
    public List<ExplorationRequestViewDto> byAdmission(@PathVariable Long admissionId) {
        return service.listByAdmission(admissionId);
    }

}
