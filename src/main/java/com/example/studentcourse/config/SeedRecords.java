package com.example.studentcourse.config;
import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;
@Component
public class SeedRecords implements CommandLineRunner {
    private final CourseRepository courses; private final StudentRepository students;
    public SeedRecords(CourseRepository courses, StudentRepository students) { this.courses = courses; this.students = students; }
    public void run(String... args) {
        if (courses.count() > 0) return;
        List<Course> saved = courses.saveAll(List.of(
            new Course("CS101","Programming Fundamentals","Dr. Jain"), new Course("DB210","Database Systems","Prof. Sen"),
            new Course("SE305","Software Engineering","Dr. Roy"), new Course("CN220","Computer Networks","Prof. Gill"),
            new Course("AI330","Artificial Intelligence","Dr. Menon"), new Course("OS240","Operating Systems","Prof. Das"),
            new Course("WEB260","Web Application Development","Dr. Kohli"), new Course("DS150","Data Structures","Prof. Rao"),
            new Course("ML410","Machine Learning","Dr. Iyer"), new Course("CL350","Cloud Platforms","Prof. Arora")));
        students.saveAll(List.of(
            new Student("Ritika Malhotra","ritika.m@example.com",3,saved.get(0)), new Student("Dev Bansal","dev.b@example.com",4,saved.get(1)),
            new Student("Sana Qureshi","sana.q@example.com",5,saved.get(2)), new Student("Aditya Suri","aditya.s@example.com",3,saved.get(3)),
            new Student("Naman Batra","naman.b@example.com",6,saved.get(4)), new Student("Tanya Khanna","tanya.k@example.com",4,saved.get(5)),
            new Student("Harsh Vohra","harsh.v@example.com",5,saved.get(6)), new Student("Pooja Rathi","pooja.r@example.com",2,saved.get(7)),
            new Student("Manav Chawla","manav.c@example.com",7,saved.get(8)), new Student("Kavya Anand","kavya.a@example.com",6,saved.get(9))));
    }
}
