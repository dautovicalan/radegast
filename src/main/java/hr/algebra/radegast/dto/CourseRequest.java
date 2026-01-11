package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Course;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequest {

    @NotBlank(message = "Course code is required")
    private String courseCode;

    @NotBlank(message = "Course name is required")
    private String courseName;

    private String description;

    @Min(value = 1, message = "Credits must be at least 1")
    private Integer credits;

    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;

    private LocalDate startDate;

    private LocalDate endDate;

    private Course.CourseStatus status;

    private String schedule;

    private String prerequisites;

    @NotNull(message = "Teacher ID is required")
    private Long teacherId;
}
