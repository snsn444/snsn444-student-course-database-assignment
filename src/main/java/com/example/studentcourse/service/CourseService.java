package com.example.studentcourse.service;
import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CourseService {
    private final CourseRepository repo;
    public CourseService(CourseRepository repo) { this.repo = repo; }
    public List<Course> all() { return repo.findAll(); }
    public Course get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Course not found")); }
    public Course save(Course course) { return repo.save(course); }
}
