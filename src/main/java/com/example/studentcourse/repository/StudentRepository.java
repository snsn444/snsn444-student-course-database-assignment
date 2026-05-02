package com.example.studentcourse.repository;
import com.example.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("""
        select s.fullName as fullName, s.email as email, s.semester as semester,
               c.code as courseCode, c.title as courseTitle, c.instructor as instructor
        from Student s inner join s.course c
        order by s.fullName
    """)
    List<StudentCourseRow> fetchEnrollmentOverview();
}
