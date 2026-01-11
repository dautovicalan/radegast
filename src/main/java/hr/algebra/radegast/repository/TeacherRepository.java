package hr.algebra.radegast.repository;

import hr.algebra.radegast.domain.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    Optional<Teacher> findByEmail(String email);

    Optional<Teacher> findByEmployeeId(String employeeId);

    List<Teacher> findByDepartment(String department);

    boolean existsByEmail(String email);

    boolean existsByEmployeeId(String employeeId);
}
