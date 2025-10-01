package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.service.EstateLoaderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/upload")
@RequiredArgsConstructor
public class UploadController {

    private final EstateLoaderService estateLoaderService;

    @PostMapping("/{source}")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file,
                                         @PathVariable String source) {
        try {
            estateLoaderService.loadFile(file.getInputStream(), source);
            return ResponseEntity.ok("File uploaded and processed for source: " + source);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}
