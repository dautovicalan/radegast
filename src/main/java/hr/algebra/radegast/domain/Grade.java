package hr.algebra.radegast.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "grades", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_id", "assessment_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "assessment_id", nullable = false)
    private Assessment assessment;

    private Double score;

    @Column(length = 1000)
    private String feedback;

    private LocalDateTime submittedAt;

    private LocalDateTime gradedAt;

    @Enumerated(EnumType.STRING)
    private GradeStatus status = GradeStatus.PENDING;

    public enum GradeStatus {
        PENDING, GRADED, LATE
    }
}
