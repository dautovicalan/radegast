package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Grade;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeResponse {

    private Long id;
    private StudentResponse student;
    private AssessmentResponse assessment;
    private Double score;
    private String feedback;
    private LocalDateTime submittedAt;
    private LocalDateTime gradedAt;
    private Grade.GradeStatus status;
}
