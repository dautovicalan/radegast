package hr.algebra.radegast.service;

import hr.algebra.radegast.domain.Assessment;
import hr.algebra.radegast.domain.Course;
import hr.algebra.radegast.dto.AssessmentRequest;
import hr.algebra.radegast.dto.AssessmentResponse;
import hr.algebra.radegast.repository.AssessmentRepository;
import hr.algebra.radegast.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AssessmentService {

    private final AssessmentRepository assessmentRepository;
    private final CourseRepository courseRepository;

    public AssessmentResponse createAssessment(AssessmentRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + request.getCourseId()));

        log.info("Creating assessment for course {}", course);
        Assessment assessment = mapToEntity(request, course);
        Assessment saved = assessmentRepository.save(assessment);
        log.info("Saved assessment {}", saved);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public AssessmentResponse getAssessmentById(Long id) {
        Assessment assessment = assessmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Assessment not found with id: " + id));
        return mapToResponse(assessment);
    }

    @Transactional(readOnly = true)
    public List<AssessmentResponse> getAllAssessments() {
        return assessmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AssessmentResponse> getAssessmentsByCourseId(Long courseId) {
        return assessmentRepository.findByCourseId(courseId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AssessmentResponse updateAssessment(Long id, AssessmentRequest request) {
        Assessment assessment = assessmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Assessment not found with id: " + id));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + request.getCourseId()));

        assessment.setTitle(request.getTitle());
        assessment.setDescription(request.getDescription());
        assessment.setType(request.getType());
        assessment.setCourse(course);
        assessment.setMaxScore(request.getMaxScore());
        assessment.setDueDate(request.getDueDate());
        assessment.setWeight(request.getWeight());

        Assessment updated = assessmentRepository.save(assessment);
        return mapToResponse(updated);
    }

    public void deleteAssessment(Long id) {
        if (!assessmentRepository.existsById(id)) {
            throw new IllegalArgumentException("Assessment not found with id: " + id);
        }
        assessmentRepository.deleteById(id);
    }

    private Assessment mapToEntity(AssessmentRequest request, Course course) {
        Assessment assessment = new Assessment();
        assessment.setTitle(request.getTitle());
        assessment.setDescription(request.getDescription());
        assessment.setType(request.getType());
        assessment.setCourse(course);
        assessment.setMaxScore(request.getMaxScore());
        assessment.setDueDate(request.getDueDate());
        assessment.setWeight(request.getWeight());
        return assessment;
    }

    private AssessmentResponse mapToResponse(Assessment assessment) {
        return new AssessmentResponse(
                assessment.getId(),
                assessment.getTitle(),
                assessment.getDescription(),
                assessment.getType(),
                assessment.getCourse().getId(),
                assessment.getCourse().getCourseName(),
                assessment.getMaxScore(),
                assessment.getDueDate(),
                assessment.getWeight()
        );
    }
}
