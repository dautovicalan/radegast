package hr.algebra.radegast.service;

import hr.algebra.radegast.domain.Assessment;
import hr.algebra.radegast.domain.Grade;
import hr.algebra.radegast.domain.Student;
import hr.algebra.radegast.dto.GradeRequest;
import hr.algebra.radegast.dto.GradeResponse;
import hr.algebra.radegast.repository.AssessmentRepository;
import hr.algebra.radegast.repository.GradeRepository;
import hr.algebra.radegast.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class GradeService {

    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final AssessmentRepository assessmentRepository;
    private final StudentService studentService;
    private final AssessmentService assessmentService;

    public GradeResponse createGrade(GradeRequest request) {
        if (gradeRepository.findByStudentIdAndAssessmentId(request.getStudentId(), request.getAssessmentId()).isPresent()) {
            throw new IllegalArgumentException("Grade already exists for this student and assessment");
        }

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + request.getStudentId()));

        Assessment assessment = assessmentRepository.findById(request.getAssessmentId())
                .orElseThrow(() -> new IllegalArgumentException("Assessment not found with id: " + request.getAssessmentId()));

        if (request.getScore() != null && request.getScore() > assessment.getMaxScore()) {
            throw new IllegalArgumentException("Score cannot exceed maximum score of " + assessment.getMaxScore());
        }

        Grade grade = new Grade();
        grade.setStudent(student);
        grade.setAssessment(assessment);
        grade.setScore(request.getScore());
        grade.setFeedback(request.getFeedback());
        grade.setSubmittedAt(LocalDateTime.now());
        grade.setStatus(request.getStatus() != null ? request.getStatus() : Grade.GradeStatus.PENDING);

        if (request.getScore() != null) {
            grade.setGradedAt(LocalDateTime.now());
        }

        Grade saved = gradeRepository.save(grade);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public GradeResponse getGradeById(Long id) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Grade not found with id: " + id));
        return mapToResponse(grade);
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getAllGrades() {
        return gradeRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getGradesByStudentId(Long studentId) {
        return gradeRepository.findByStudentId(studentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GradeResponse> getGradesByAssessmentId(Long assessmentId) {
        return gradeRepository.findByAssessmentId(assessmentId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public GradeResponse updateGrade(Long id, GradeRequest request) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Grade not found with id: " + id));

        Assessment assessment = grade.getAssessment();
        if (request.getScore() != null && request.getScore() > assessment.getMaxScore()) {
            throw new IllegalArgumentException("Score cannot exceed maximum score of " + assessment.getMaxScore());
        }

        grade.setScore(request.getScore());
        grade.setFeedback(request.getFeedback());
        grade.setStatus(request.getStatus() != null ? request.getStatus() : grade.getStatus());

        if (request.getScore() != null && grade.getGradedAt() == null) {
            grade.setGradedAt(LocalDateTime.now());
        }

        Grade updated = gradeRepository.save(grade);
        return mapToResponse(updated);
    }

    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new IllegalArgumentException("Grade not found with id: " + id);
        }
        gradeRepository.deleteById(id);
    }

    private GradeResponse mapToResponse(Grade grade) {
        return new GradeResponse(
                grade.getId(),
                studentService.getStudentById(grade.getStudent().getId()),
                assessmentService.getAssessmentById(grade.getAssessment().getId()),
                grade.getScore(),
                grade.getFeedback(),
                grade.getSubmittedAt(),
                grade.getGradedAt(),
                grade.getStatus()
        );
    }
}
