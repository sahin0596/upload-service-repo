package az.uploadservice.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ReportService {

    public Map<String, Object> generateReport(String jobId,
                                              StorageService.StoredFile stored,
                                              String staticRes,
                                              String sandboxRes,
                                              Map<String, Object> score) {
        return Map.of(
                "jobId", jobId,
                "file", stored.meta(),
                "static", staticRes,
                "sandbox", sandboxRes,
                "score", score,
                "status", "COMPLETED"
        );
    }
}
