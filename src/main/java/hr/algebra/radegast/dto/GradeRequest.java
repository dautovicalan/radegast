package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Grade;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeRequest {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Assessment ID is required")
    private Long assessmentId;

    @Min(value = 0, message = "Score must be positive")
    private Double score;

    private String feedback;

    private Grade.GradeStatus status;
}
