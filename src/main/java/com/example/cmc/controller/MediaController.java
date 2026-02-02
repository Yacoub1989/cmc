package com.example.cmc.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourceRegion;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/media")
@CrossOrigin(origins = "*") // si frontend sur 4200
public class MediaController {

    private static final long CHUNK_SIZE = 1024 * 1024; // 1MB

    @GetMapping(value = "/explorations/{filename}")
    public ResponseEntity<ResourceRegion> streamExplorationVideo(
            @PathVariable String filename,
            @RequestHeader HttpHeaders headers
    ) {
        Path path = Paths.get("uploads/explorations").resolve(filename).normalize();
        Resource video = new FileSystemResource(path.toFile());

        if (!video.exists() || !video.isReadable()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        long contentLength;
        try {
            contentLength = video.contentLength();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

        // Lire le Range si présent
        HttpRange range = headers.getRange().isEmpty() ? null : headers.getRange().get(0);

        long start = 0;
        long end = Math.min(CHUNK_SIZE, contentLength) - 1;

        if (range != null) {
            start = range.getRangeStart(contentLength);
            end = range.getRangeEnd(contentLength);
            long rangeLength = end - start + 1;

            // Limiter le chunk pour éviter de renvoyer trop grand
            if (rangeLength > CHUNK_SIZE) {
                end = start + CHUNK_SIZE - 1;
            }
        }

        ResourceRegion region = new ResourceRegion(video, start, end - start + 1);

        MediaType mediaType = MediaTypeFactory.getMediaType(video)
                .orElse(MediaType.valueOf("video/mp4"));

        return ResponseEntity.status(HttpStatus.PARTIAL_CONTENT) // 206
                .contentType(mediaType)
                .header(HttpHeaders.ACCEPT_RANGES, "bytes")
                .body(region);
    }
}
