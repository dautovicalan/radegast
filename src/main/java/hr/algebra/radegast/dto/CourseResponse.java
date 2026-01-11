package hr.algebra.radegast.dto;

import hr.algebra.radegast.domain.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse {

    private Long id;
    private String courseCode;
    private String courseName;
    private String description;
    private Integer credits;
    private Integer capacity;
    private LocalDate startDate;
    private LocalDate endDate;
    private Course.CourseStatus status;
    private String schedule;
    private String prerequisites;
    private TeacherResponse teacher;
}
