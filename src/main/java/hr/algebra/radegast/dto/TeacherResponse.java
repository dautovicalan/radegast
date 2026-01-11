package hr.algebra.radegast.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String employeeId;
    private String department;
    private String phoneNumber;
    private String specialization;
}
