package hr.algebra.radegast.service;

import hr.algebra.radegast.domain.Student;
import hr.algebra.radegast.dto.StudentRequest;
import hr.algebra.radegast.dto.StudentResponse;
import hr.algebra.radegast.repository.StudentRepository;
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
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;
    private StudentRequest studentRequest;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setFirstName("John");
        student.setLastName("Doe");
        student.setEmail("john.doe@example.com");
        student.setStudentId("STU001");
        student.setDateOfBirth(LocalDate.of(2000, 1, 15));
        student.setEnrollmentDate(LocalDate.now());
        student.setPhoneNumber("123456789");

        studentRequest = new StudentRequest();
        studentRequest.setFirstName("John");
        studentRequest.setLastName("Doe");
        studentRequest.setEmail("john.doe@example.com");
        studentRequest.setStudentId("STU001");
        studentRequest.setDateOfBirth(LocalDate.of(2000, 1, 15));
        studentRequest.setEnrollmentDate(LocalDate.now());
        studentRequest.setPhoneNumber("123456789");
    }

    @Test
    void createStudent_Success() {
        when(studentRepository.existsByEmail(studentRequest.getEmail())).thenReturn(false);
        when(studentRepository.existsByStudentId(studentRequest.getStudentId())).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        StudentResponse response = studentService.createStudent(studentRequest);

        assertNotNull(response);
        assertEquals("John", response.getFirstName());
        assertEquals("john.doe@example.com", response.getEmail());
        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    void createStudent_DuplicateEmail_ThrowsException() {
        when(studentRepository.existsByEmail(studentRequest.getEmail())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> studentService.createStudent(studentRequest));

        assertEquals("Email already exists", exception.getMessage());
        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void getStudentById_Success() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponse response = studentService.getStudentById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("John", response.getFirstName());
    }

    @Test
    void getStudentById_NotFound_ThrowsException() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> studentService.getStudentById(99L));

        assertEquals("Student not found with id: 99", exception.getMessage());
    }

    @Test
    void deleteStudent_Success() {
        when(studentRepository.existsById(1L)).thenReturn(true);
        doNothing().when(studentRepository).deleteById(1L);

        assertDoesNotThrow(() -> studentService.deleteStudent(1L));
        verify(studentRepository, times(1)).deleteById(1L);
    }
}
