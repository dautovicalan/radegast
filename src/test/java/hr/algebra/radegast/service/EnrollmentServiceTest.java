package hr.algebra.radegast.service;

import hr.algebra.radegast.domain.Course;
import hr.algebra.radegast.domain.Enrollment;
import hr.algebra.radegast.domain.Student;
import hr.algebra.radegast.dto.CourseResponse;
import hr.algebra.radegast.dto.EnrollmentRequest;
import hr.algebra.radegast.dto.EnrollmentResponse;
import hr.algebra.radegast.dto.StudentResponse;
import hr.algebra.radegast.repository.CourseRepository;
import hr.algebra.radegast.repository.EnrollmentRepository;
import hr.algebra.radegast.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private StudentService studentService;

    @Mock
    private CourseService courseService;

    @InjectMocks
    private EnrollmentService enrollmentService;

    private Student student;
    private Course course;
    private Enrollment enrollment;
    private EnrollmentRequest enrollmentRequest;
    private StudentResponse studentResponse;
    private CourseResponse courseResponse;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setFirstName("John");
        student.setLastName("Doe");

        course = new Course();
        course.setId(1L);
        course.setCourseCode("CS101");
        course.setCourseName("Intro to Programming");

        enrollment = new Enrollment();
        enrollment.setId(1L);
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setStatus(Enrollment.EnrollmentStatus.ACTIVE);

        enrollmentRequest = new EnrollmentRequest();
        enrollmentRequest.setStudentId(1L);
        enrollmentRequest.setCourseId(1L);

        studentResponse = new StudentResponse(1L, "John", "Doe", "john@example.com", "STU001", null, null, null);
        courseResponse = new CourseResponse(1L, "CS101", "Intro to Programming", null, 3, 30, null, null, null, null, null, null);
    }

    @Test
    void createEnrollment_Success() {
        when(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).thenReturn(false);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(enrollmentRepository.save(any(Enrollment.class))).thenReturn(enrollment);
        when(studentService.getStudentById(1L)).thenReturn(studentResponse);
        when(courseService.getCourseById(1L)).thenReturn(courseResponse);

        EnrollmentResponse response = enrollmentService.createEnrollment(enrollmentRequest);

        assertNotNull(response);
        assertEquals(Enrollment.EnrollmentStatus.ACTIVE, response.getStatus());
        verify(enrollmentRepository, times(1)).save(any(Enrollment.class));
    }

    @Test
    void createEnrollment_AlreadyEnrolled_ThrowsException() {
        when(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.createEnrollment(enrollmentRequest));

        assertEquals("Student is already enrolled in this course", exception.getMessage());
        verify(enrollmentRepository, never()).save(any(Enrollment.class));
    }

    @Test
    void createEnrollment_StudentNotFound_ThrowsException() {
        when(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).thenReturn(false);
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.createEnrollment(enrollmentRequest));

        assertEquals("Student not found with id: 1", exception.getMessage());
    }

    @Test
    void updateEnrollmentStatus_ToCompleted_SetsCompletionDate() {
        when(enrollmentRepository.findById(1L)).thenReturn(Optional.of(enrollment));
        when(enrollmentRepository.save(any(Enrollment.class))).thenReturn(enrollment);
        when(studentService.getStudentById(1L)).thenReturn(studentResponse);
        when(courseService.getCourseById(1L)).thenReturn(courseResponse);

        EnrollmentResponse response = enrollmentService.updateEnrollmentStatus(1L, Enrollment.EnrollmentStatus.COMPLETED);

        assertNotNull(response);
        verify(enrollmentRepository, times(1)).save(any(Enrollment.class));
    }

    @Test
    void deleteEnrollment_NotFound_ThrowsException() {
        when(enrollmentRepository.existsById(99L)).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> enrollmentService.deleteEnrollment(99L));

        assertEquals("Enrollment not found with id: 99", exception.getMessage());
    }
}
