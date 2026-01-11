package hr.algebra.radegast.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String studentId;
    private LocalDate dateOfBirth;
    private LocalDate enrollmentDate;
    private String phoneNumber;
}
