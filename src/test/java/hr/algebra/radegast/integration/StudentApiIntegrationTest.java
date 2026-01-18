package hr.algebra.radegast.integration;

import hr.algebra.radegast.dto.StudentRequest;
import hr.algebra.radegast.dto.StudentResponse;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class StudentApiIntegrationTest extends BaseIntegrationTest {

    @Test
    void createStudent_ShouldReturnCreatedStudent() {
        StudentRequest request = createStudentRequest("test.student@example.com", "TEST001");

        given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/students")
        .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("firstName", equalTo("Test"))
                .body("email", equalTo("test.student@example.com"));
    }

    @Test
    void createStudent_DuplicateEmail_ShouldReturnBadRequest() {
        StudentRequest request = createStudentRequest("duplicate@example.com", "DUP001");

        given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/students")
        .then()
                .statusCode(201);

        StudentRequest duplicateRequest = createStudentRequest("duplicate@example.com", "DUP002");

        given()
                .contentType(ContentType.JSON)
                .body(duplicateRequest)
        .when()
                .post("/students")
        .then()
                .statusCode(400);
    }

    @Test
    void getStudentById_ShouldReturnStudent() {
        StudentRequest request = createStudentRequest("get.test@example.com", "GET001");

        StudentResponse created = given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/students")
        .then()
                .statusCode(201)
                .extract()
                .as(StudentResponse.class);

        given()
        .when()
                .get("/students/" + created.getId())
        .then()
                .statusCode(200)
                .body("firstName", equalTo("Test"))
                .body("email", equalTo("get.test@example.com"));
    }

    @Test
    void deleteStudent_ShouldReturnNoContent() {
        StudentRequest request = createStudentRequest("delete.test@example.com", "DEL001");

        StudentResponse created = given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/students")
        .then()
                .statusCode(201)
                .extract()
                .as(StudentResponse.class);

        given()
        .when()
                .delete("/students/" + created.getId())
        .then()
                .statusCode(204);

        given()
        .when()
                .get("/students/" + created.getId())
        .then()
                .statusCode(400);
    }

    private StudentRequest createStudentRequest(String email, String studentId) {
        StudentRequest request = new StudentRequest();
        request.setFirstName("Test");
        request.setLastName("Student");
        request.setEmail(email);
        request.setStudentId(studentId);
        request.setDateOfBirth(LocalDate.of(2000, 1, 1));
        request.setEnrollmentDate(LocalDate.now());
        request.setPhoneNumber("+385991234567");
        return request;
    }
}
