package az.uploadservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StaticAnalysisService {

    public String analyze(java.nio.file.Path path) {
        log.info("Static analysis started for {}", path);
        // minimal YARA/heuristic placeholder
        return "{\"yara_hits\":[], \"entropy\":6.8}";
    }
}
