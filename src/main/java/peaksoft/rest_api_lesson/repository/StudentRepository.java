package peaksoft.rest_api_lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import peaksoft.rest_api_lesson.dto.student.StudentResponse;
import peaksoft.rest_api_lesson.entity.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("select new peaksoft.rest_api_lesson.dto.student.StudentResponse(u.id,u.firstName,u.lastName,u.email,s.age,s.registrationDate)from Student s join s.user u")
    List<StudentResponse> getAllStudent();
}
