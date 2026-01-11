package hr.algebra.radegast.service;

import hr.algebra.radegast.domain.Course;
import hr.algebra.radegast.domain.Teacher;
import hr.algebra.radegast.dto.CourseRequest;
import hr.algebra.radegast.dto.CourseResponse;
import hr.algebra.radegast.dto.TeacherResponse;
import hr.algebra.radegast.repository.CourseRepository;
import hr.algebra.radegast.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public CourseResponse createCourse(CourseRequest request) {
        if (courseRepository.existsByCourseCode(request.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists");
        }

        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found with id: " + request.getTeacherId()));

        Course course = mapToEntity(request, teacher);
        Course saved = courseRepository.save(course);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
        return mapToResponse(course);
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getCoursesByStatus(Course.CourseStatus status) {
        return courseRepository.findByStatus(status).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));

        if (!course.getCourseCode().equals(request.getCourseCode()) && courseRepository.existsByCourseCode(request.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists");
        }

        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found with id: " + request.getTeacherId()));

        course.setCourseCode(request.getCourseCode());
        course.setCourseName(request.getCourseName());
        course.setDescription(request.getDescription());
        course.setCredits(request.getCredits());
        course.setCapacity(request.getCapacity());
        course.setStartDate(request.getStartDate());
        course.setEndDate(request.getEndDate());
        course.setStatus(request.getStatus() != null ? request.getStatus() : Course.CourseStatus.ACTIVE);
        course.setSchedule(request.getSchedule());
        course.setPrerequisites(request.getPrerequisites());
        course.setTeacher(teacher);

        Course updated = courseRepository.save(course);
        return mapToResponse(updated);
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new IllegalArgumentException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    private Course mapToEntity(CourseRequest request, Teacher teacher) {
        Course course = new Course();
        course.setCourseCode(request.getCourseCode());
        course.setCourseName(request.getCourseName());
        course.setDescription(request.getDescription());
        course.setCredits(request.getCredits());
        course.setCapacity(request.getCapacity());
        course.setStartDate(request.getStartDate());
        course.setEndDate(request.getEndDate());
        course.setStatus(request.getStatus() != null ? request.getStatus() : Course.CourseStatus.ACTIVE);
        course.setSchedule(request.getSchedule());
        course.setPrerequisites(request.getPrerequisites());
        course.setTeacher(teacher);
        return course;
    }

    private CourseResponse mapToResponse(Course course) {
        TeacherResponse teacherResponse = null;
        if (course.getTeacher() != null) {
            Teacher teacher = course.getTeacher();
            teacherResponse = new TeacherResponse(
                    teacher.getId(),
                    teacher.getFirstName(),
                    teacher.getLastName(),
                    teacher.getEmail(),
                    teacher.getEmployeeId(),
                    teacher.getDepartment(),
                    teacher.getPhoneNumber(),
                    teacher.getSpecialization()
            );
        }

        return new CourseResponse(
                course.getId(),
                course.getCourseCode(),
                course.getCourseName(),
                course.getDescription(),
                course.getCredits(),
                course.getCapacity(),
                course.getStartDate(),
                course.getEndDate(),
                course.getStatus(),
                course.getSchedule(),
                course.getPrerequisites(),
                teacherResponse
        );
    }
}
