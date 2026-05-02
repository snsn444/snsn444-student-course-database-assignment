package com.example.studentcourse.repository;
import com.example.studentcourse.config.SeedRecords;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest @Import(SeedRecords.class)
class StudentRepositoryTest {
    @Autowired CourseRepository courses; @Autowired StudentRepository students;
    @Test void seedCountsAreTenEach() { assertThat(courses.count()).isEqualTo(10); assertThat(students.count()).isEqualTo(10); }
    @Test void joinOverviewContainsCourseAndStudentColumns() { assertThat(students.fetchEnrollmentOverview()).hasSize(10).allSatisfy(r -> assertThat(r.getCourseCode()).isNotBlank()); }
}
