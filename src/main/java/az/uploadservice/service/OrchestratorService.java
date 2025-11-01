package az.uploadservice.service;

import az.uploadservice.util.HashUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrchestratorService {

    private final StorageService storageService;
    private final StaticAnalysisService staticAnalysisService;
    private final SandboxDispatcherService sandboxDispatcherService;
    private final ScoringService scoringService;
    private final ReportService reportService;

    public Map<String, Object> handleFileUpload(MultipartFile file) {
        String jobId = UUID.randomUUID().toString();
        try {
            var stored = storageService.storeFile(jobId, file);
            var staticRes = staticAnalysisService.analyze(stored.path());
            var sandboxRes = sandboxDispatcherService.dispatch(stored.path());
            var score = scoringService.calculate(staticRes, sandboxRes);
            return reportService.generateReport(jobId, stored, staticRes, sandboxRes, score);
        } catch (Exception e) {
            log.error("Job {} failed: {}", jobId, e.getMessage());
            return Map.of("jobId", jobId, "status", "FAILED", "error", e.getMessage());
        }
    }

    public Map<String, Object> handleUrl(String url) {
        log.info("Downloading file from URL: {}", url);
        return Map.of("jobId", UUID.randomUUID().toString(),
                "source", url,
                "status", "DOWNLOADED");
    }
}
