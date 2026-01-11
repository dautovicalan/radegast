package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Enrollment;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponse {

    private Long id;
    private StudentResponse student;
    private CourseResponse course;
    private LocalDateTime enrollmentDate;
    private Enrollment.EnrollmentStatus status;
    private LocalDateTime completionDate;
}
