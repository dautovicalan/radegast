package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Assessment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentResponse {

    private Long id;
    private String title;
    private String description;
    private Assessment.AssessmentType type;
    private Long courseId;
    private String courseName;
    private Double maxScore;
    private LocalDateTime dueDate;
    private Integer weight;
}
