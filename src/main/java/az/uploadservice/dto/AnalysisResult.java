package az.uploadservice.dto;
import az.uploadservice.dto.enums.RiskLevel;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "analysis_result")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobId;

    @Lob
    private String staticReportJson;

    @Lob
    private String sandboxReportJson;

    @Lob
    private String enrichmentJson;

    private Integer ruleScore;
    private Integer aiScore;
    private Integer finalScore;

    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;
}
