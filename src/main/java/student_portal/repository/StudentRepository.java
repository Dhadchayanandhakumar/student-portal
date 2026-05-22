package student_portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import student_portal.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}