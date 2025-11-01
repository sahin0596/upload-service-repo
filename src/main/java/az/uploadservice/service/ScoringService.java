package az.uploadservice.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ScoringService {

    public Map<String, Object> calculate(String staticRes, String sandboxRes) {
        int ruleScore = 60;
        int aiScore = 50;
        int finalScore = (int)(ruleScore * 0.6 + aiScore * 0.4);
        String risk = finalScore < 30 ? "LOW" :
                finalScore < 60 ? "MEDIUM" :
                        finalScore < 80 ? "HIGH" : "CRITICAL";
        return Map.of("ruleScore", ruleScore,
                "aiScore", aiScore,
                "finalScore", finalScore,
                "risk", risk);
    }
}
