package az.uploadservice.controller;

import az.uploadservice.service.OrchestratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class UploadController {

    private final OrchestratorService orchestratorService;

    @PostMapping("/analyze/file")
    public ResponseEntity<?> analyzeFile(@RequestPart("file") MultipartFile file) {
        return ResponseEntity.accepted().body(orchestratorService.handleFileUpload(file));
    }

    @PostMapping("/analyze/url")
    public ResponseEntity<?> analyzeUrl(@RequestParam String url) {
        return ResponseEntity.accepted().body(orchestratorService.handleUrl(url));
    }
}
