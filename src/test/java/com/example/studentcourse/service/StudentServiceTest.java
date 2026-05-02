package com.example.studentcourse.service;
import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repo; @Mock CourseService courses; @InjectMocks StudentService service;
    @Test void createConnectsStudentToSelectedCourse() {
        Course course = new Course("T101","Testing","Prof. Test"); Student s = new Student("A","a@b.com",1,null);
        when(courses.get(4L)).thenReturn(course); when(repo.save(s)).thenReturn(s);
        assertThat(service.create(s,4L).getCourse()).isSameAs(course);
    }
    @Test void reviseCopiesFormFields() {
        Student existing = new Student("Old","old@example.com",1,new Course("A","A","A"));
        Course newer = new Course("B","B","B"); Student form = new Student("New","new@example.com",6,null);
        when(repo.findById(8L)).thenReturn(Optional.of(existing)); when(courses.get(2L)).thenReturn(newer); when(repo.save(existing)).thenReturn(existing);
        Student updated = service.revise(8L, form, 2L);
        assertThat(updated.getFullName()).isEqualTo("New"); assertThat(updated.getSemester()).isEqualTo(6); assertThat(updated.getCourse()).isSameAs(newer);
    }
}
