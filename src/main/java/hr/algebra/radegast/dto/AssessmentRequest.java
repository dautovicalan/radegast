package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Assessment;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Assessment type is required")
    private Assessment.AssessmentType type;

    @NotNull(message = "Course ID is required")
    private Long courseId;

    @Min(value = 0, message = "Max score must be positive")
    private Double maxScore;

    private LocalDateTime dueDate;

    @Min(value = 0, message = "Weight must be positive")
    private Integer weight;
}
