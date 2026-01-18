package hr.algebra.radegast.integration;

import hr.algebra.radegast.dto.CourseRequest;
import hr.algebra.radegast.dto.CourseResponse;
import hr.algebra.radegast.dto.TeacherRequest;
import hr.algebra.radegast.dto.TeacherResponse;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

class CourseApiIntegrationTest extends BaseIntegrationTest {

    private Long teacherId;

    @BeforeEach
    void setUp() {
        super.setUpRestAssured();

        TeacherRequest teacherRequest = new TeacherRequest();
        teacherRequest.setFirstName("Course");
        teacherRequest.setLastName("Teacher");
        teacherRequest.setEmail("course.teacher" + System.currentTimeMillis() + "@example.com");
        teacherRequest.setEmployeeId("EMP" + System.currentTimeMillis());
        teacherRequest.setDepartment("Computer Science");
        teacherRequest.setSpecialization("Programming");

        TeacherResponse teacherResponse = given()
                .contentType(ContentType.JSON)
                .body(teacherRequest)
        .when()
                .post("/teachers")
        .then()
                .statusCode(201)
                .extract()
                .as(TeacherResponse.class);

        teacherId = teacherResponse.getId();
    }

    @Test
    void createCourse_ShouldReturnCreatedCourse() {
        CourseRequest request = createCourseRequest("CS101-" + System.currentTimeMillis());

        given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/courses")
        .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("courseName", equalTo("Introduction to Programming"))
                .body("teacher", notNullValue());
    }

    @Test
    void createCourse_DuplicateCode_ShouldReturnBadRequest() {
        String courseCode = "DUP-" + System.currentTimeMillis();
        CourseRequest request = createCourseRequest(courseCode);

        given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/courses")
        .then()
                .statusCode(201);

        CourseRequest duplicateRequest = createCourseRequest(courseCode);

        given()
                .contentType(ContentType.JSON)
                .body(duplicateRequest)
        .when()
                .post("/courses")
        .then()
                .statusCode(400);
    }

    @Test
    void getCourseById_ShouldReturnCourseWithTeacher() {
        String courseCode = "GET-" + System.currentTimeMillis();
        CourseRequest request = createCourseRequest(courseCode);

        CourseResponse created = given()
                .contentType(ContentType.JSON)
                .body(request)
        .when()
                .post("/courses")
        .then()
                .statusCode(201)
                .extract()
                .as(CourseResponse.class);

        given()
        .when()
                .get("/courses/" + created.getId())
        .then()
                .statusCode(200)
                .body("courseCode", equalTo(courseCode))
                .body("teacher", notNullValue());
    }

    private CourseRequest createCourseRequest(String courseCode) {
        CourseRequest request = new CourseRequest();
        request.setCourseCode(courseCode);
        request.setCourseName("Introduction to Programming");
        request.setDescription("Learn programming basics");
        request.setCredits(6);
        request.setCapacity(30);
        request.setStartDate(LocalDate.now());
        request.setEndDate(LocalDate.now().plusMonths(4));
        request.setSchedule("Mon/Wed 10:00-12:00");
        request.setTeacherId(teacherId);
        return request;
    }
}
