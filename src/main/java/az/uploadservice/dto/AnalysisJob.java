package az.uploadservice.dto;

import az.uploadservice.dto.enums.AnalysisStage;
import az.uploadservice.dto.enums.JobStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "analysis_job")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // UI-ya dərhal qaytarılacaq public id
    @Column(unique = true, nullable = false, updatable = false)
    private String jobId;

    private String originalFilename;
    private String sourceUrl;
    private Long fileSize;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    @Enumerated(EnumType.STRING)
    private AnalysisStage currentStage;

    // storage-da təhlükəsiz yol
    private String safePath;

    // mime + extension mismatch tutmaq üçün
    private String detectedMime;
    private String declaredExtension;
    private String sha256;

    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    @Lob
    private String errorMessage;
}
