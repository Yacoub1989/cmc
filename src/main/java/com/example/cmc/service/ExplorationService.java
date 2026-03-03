package com.example.cmc.service;

import com.example.cmc.model.*;
import com.example.cmc.dto.*;
import com.example.cmc.repository.ExplorationRequestRepository;
import com.example.cmc.repository.ExplorationResultRepository;
import com.example.cmc.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExplorationService {

    @Autowired
    private  ExplorationRequestRepository requestRepo;
    @Autowired
    private  ExplorationResultRepository resultRepo;
    @Autowired
    private  FileStorageService storage;

    @Autowired
    private UserRepository userRepository;

    // 1) Création demande (docteur)
    public ExplorationRequestDto createRequest(ExplorationRequestDto dto) {

        AppUser user = getCurrentUser();
        ExplorationRequest req = ExplorationRequest.builder()
                .admissionId(dto.getAdmissionId())
                .patientNom(dto.getPatientNom())
                .explorations(dto.getExplorations() == null ? List.of() : dto.getExplorations())
                .urgence(dto.getUrgence() == null ? Urgence.NORMAL : Urgence.valueOf(dto.getUrgence()))
                .note(dto.getNote())
                .status(ExplorationStatus.DEMANDEE)
                .user(user)
                .build();

        req = requestRepo.save(req);
        return toDto(req);
    }

    // 2) Liste dashboard
    public List<ExplorationRequestDto> list(String status) {
        List<ExplorationRequest> rows;
        if (status == null || status.isBlank()) {
            rows = requestRepo.findAllByOrderByCreatedAtDesc();
        } else {
            rows = requestRepo.findByStatusOrderByCreatedAtDesc(ExplorationStatus.valueOf(status));
        }
        return rows.stream().map(this::toDto).toList();
    }

    // 3) Détail
    public ExplorationRequestDto getRequest(Long id) {
        ExplorationRequest req = requestRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Exploration request not found"));
        return toDto(req);
    }

    // 4) Save résultat (texte + vidéo)
    @Transactional
    public ExplorationResultDto saveResult(Long requestId, String resultText, MultipartFile video) throws IOException {
        ExplorationRequest req = requestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Exploration request not found"));

        String videoUrl = storage.saveVideo(video);

        ExplorationResult res = resultRepo.findByRequestId(requestId).orElse(null);
        if (res == null) {
            res = ExplorationResult.builder().request(req).build();
        }

        res.setResultText(resultText);
        if (videoUrl != null) res.setVideoUrl(videoUrl);
        System.out.println("videoUrllll  -- "+videoUrl);
        res = resultRepo.save(res);

        // logique: dès qu'on enregistre un résultat => EN_COURS si pas terminée
        if (req.getStatus() == ExplorationStatus.DEMANDEE) {
            req.setStatus(ExplorationStatus.EN_COURS);
            requestRepo.save(req);
        }

        return toDto(res);
    }

    // 5) Update status
    public void updateStatus(Long requestId, String status) {
        ExplorationRequest req = requestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Exploration request not found"));
        req.setStatus(ExplorationStatus.valueOf(status));
        requestRepo.save(req);
    }

    // Mappers
    private ExplorationRequestDto toDto(ExplorationRequest r) {
        return ExplorationRequestDto.builder()
                .id(r.getId())
                .admissionId(r.getAdmissionId())
                .patientNom(r.getPatientNom())
                .explorations(r.getExplorations())
                .urgence(r.getUrgence() == null ? null : r.getUrgence().name())
                .note(r.getNote())
                .status(r.getStatus() == null ? null : r.getStatus().name())
                .createdAt(r.getCreatedAt())
                .build();
    }

    private ExplorationResultDto toDto(ExplorationResult r) {
        return ExplorationResultDto.builder()
                .id(r.getId())
                .requestId(r.getRequest().getId())
                .resultText(r.getResultText())
                .videoUrl(r.getVideoUrl())
                .createdAt(r.getCreatedAt())
                .build();
    }

    public List<ExplorationRequestViewDto> listByAdmission(Long admissionId) {
        var rows = requestRepo.findByAdmissionIdOrderByCreatedAtDesc(admissionId);

        return rows.stream().map(req -> {
            var resOpt = resultRepo.findByRequestId(req.getId());

            return ExplorationRequestViewDto.builder()
                    .id(req.getId())
                    .admissionId(req.getAdmissionId())
                    .patientNom(req.getPatientNom())
                    .explorations(req.getExplorations())
                    .urgence(req.getUrgence() == null ? null : req.getUrgence().name())
                    .note(req.getNote())
                    .status(req.getStatus() == null ? null : req.getStatus().name())
                    .createdAt(req.getCreatedAt())
                    .resultText(resOpt.map(r -> r.getResultText()).orElse(null))
                    .videoUrl(resOpt.map(r -> "http://localhost:7777"+r.getVideoUrl()).orElse(null))
                    .build();
        }).toList();
    }


    private AppUser getCurrentUser() {
        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
