package az.uploadservice.dto.enums;

public enum AnalysisStage {
    UPLOAD,
    URL_FETCH,
    SANITY_CHECK,
    STATIC_ANALYSIS,
    SANDBOX_ANALYSIS,
    SCORING,
    REPORTING
}