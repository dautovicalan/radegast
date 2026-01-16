package hr.algebra.radegast.service;

import hr.algebra.radegast.domain.Course;
import hr.algebra.radegast.domain.Teacher;
import hr.algebra.radegast.dto.CourseRequest;
import hr.algebra.radegast.dto.CourseResponse;
import hr.algebra.radegast.repository.CourseRepository;
import hr.algebra.radegast.repository.TeacherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private TeacherRepository teacherRepository;

    @InjectMocks
    private CourseService courseService;

    private Course course;
    private Teacher teacher;
    private CourseRequest courseRequest;

    @BeforeEach
    void setUp() {
        teacher = new Teacher();
        teacher.setId(1L);
        teacher.setFirstName("Jane");
        teacher.setLastName("Smith");
        teacher.setEmail("jane.smith@example.com");
        teacher.setEmployeeId("EMP001");
        teacher.setDepartment("Computer Science");

        course = new Course();
        course.setId(1L);
        course.setCourseCode("CS101");
        course.setCourseName("Introduction to Programming");
        course.setDescription("Basic programming concepts");
        course.setCredits(3);
        course.setCapacity(30);
        course.setStartDate(LocalDate.now());
        course.setEndDate(LocalDate.now().plusMonths(4));
        course.setStatus(Course.CourseStatus.ACTIVE);
        course.setTeacher(teacher);

        courseRequest = new CourseRequest();
        courseRequest.setCourseCode("CS101");
        courseRequest.setCourseName("Introduction to Programming");
        courseRequest.setDescription("Basic programming concepts");
        courseRequest.setCredits(3);
        courseRequest.setCapacity(30);
        courseRequest.setStartDate(LocalDate.now());
        courseRequest.setEndDate(LocalDate.now().plusMonths(4));
        courseRequest.setTeacherId(1L);
    }

    @Test
    void createCourse_Success() {
        when(courseRepository.existsByCourseCode(courseRequest.getCourseCode())).thenReturn(false);
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));
        when(courseRepository.save(any(Course.class))).thenReturn(course);

        CourseResponse response = courseService.createCourse(courseRequest);

        assertNotNull(response);
        assertEquals("CS101", response.getCourseCode());
        assertEquals("Introduction to Programming", response.getCourseName());
        verify(courseRepository, times(1)).save(any(Course.class));
    }

    @Test
    void createCourse_DuplicateCode_ThrowsException() {
        when(courseRepository.existsByCourseCode(courseRequest.getCourseCode())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> courseService.createCourse(courseRequest));

        assertEquals("Course code already exists", exception.getMessage());
        verify(courseRepository, never()).save(any(Course.class));
    }

    @Test
    void createCourse_TeacherNotFound_ThrowsException() {
        when(courseRepository.existsByCourseCode(courseRequest.getCourseCode())).thenReturn(false);
        when(teacherRepository.findById(1L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> courseService.createCourse(courseRequest));

        assertEquals("Teacher not found with id: 1", exception.getMessage());
    }

    @Test
    void getCourseById_Success() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        CourseResponse response = courseService.getCourseById(1L);

        assertNotNull(response);
        assertEquals("CS101", response.getCourseCode());
        assertNotNull(response.getTeacher());
    }

    @Test
    void deleteCourse_NotFound_ThrowsException() {
        when(courseRepository.existsById(99L)).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> courseService.deleteCourse(99L));

        assertEquals("Course not found with id: 99", exception.getMessage());
    }
}
