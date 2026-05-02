package com.example.studentcourse.service;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.StudentCourseRow;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repo; private final CourseService courses;
    public StudentService(StudentRepository repo, CourseService courses) { this.repo = repo; this.courses = courses; }
    public List<Student> all() { return repo.findAll(); }
    public Student get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found")); }
    public List<StudentCourseRow> overview() { return repo.fetchEnrollmentOverview(); }
    @Transactional public Student create(Student student, Long courseId) { student.setCourse(courses.get(courseId)); return repo.save(student); }
    @Transactional public Student revise(Long id, Student form, Long courseId) {
        Student current = get(id);
        current.setFullName(form.getFullName()); current.setEmail(form.getEmail()); current.setSemester(form.getSemester());
        current.setCourse(courses.get(courseId));
        return repo.save(current);
    }
}
