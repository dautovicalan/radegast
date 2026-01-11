package hr.algebra.radegast.repository;

import hr.algebra.radegast.domain.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

    List<Grade> findByStudentId(Long studentId);

    List<Grade> findByAssessmentId(Long assessmentId);

    Optional<Grade> findByStudentIdAndAssessmentId(Long studentId, Long assessmentId);

    List<Grade> findByStatus(Grade.GradeStatus status);
}
