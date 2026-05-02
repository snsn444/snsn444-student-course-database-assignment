package com.example.studentcourse.controller;
import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.service.CourseService;
import com.example.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class AcademicController {
    private final CourseService courses; private final StudentService students;
    public AcademicController(CourseService courses, StudentService students) { this.courses = courses; this.students = students; }
    @GetMapping({"/","/students"}) public String students(Model model) {
        model.addAttribute("students", students.all()); model.addAttribute("overview", students.overview()); return "students";
    }
    @GetMapping("/students/new") public String addStudent(Model model) {
        model.addAttribute("student", new Student()); model.addAttribute("courses", courses.all()); return "student-form";
    }
    @PostMapping("/students") public String saveStudent(@Valid @ModelAttribute Student student, BindingResult result, @RequestParam Long courseId, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) { model.addAttribute("courses", courses.all()); return "student-form"; }
        try { students.create(student, courseId); ra.addFlashAttribute("message","Student record added."); return "redirect:/students"; }
        catch (DataIntegrityViolationException ex) { model.addAttribute("error","Email must be unique."); model.addAttribute("courses", courses.all()); return "student-form"; }
    }
    @GetMapping("/students/{id}/edit") public String editStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", students.get(id)); model.addAttribute("courses", courses.all()); return "student-edit";
    }
    @PostMapping("/students/{id}") public String updateStudent(@PathVariable Long id, @Valid @ModelAttribute Student student, BindingResult result, @RequestParam Long courseId, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) { model.addAttribute("courses", courses.all()); return "student-edit"; }
        try { students.revise(id, student, courseId); ra.addFlashAttribute("message","Student record updated."); return "redirect:/students"; }
        catch (DataIntegrityViolationException ex) { model.addAttribute("error","Email must stay unique."); model.addAttribute("courses", courses.all()); return "student-edit"; }
    }
    @GetMapping("/courses") public String courses(Model model) { model.addAttribute("courses", courses.all()); return "courses"; }
    @GetMapping("/courses/new") public String addCourse(Model model) { model.addAttribute("course", new Course()); return "course-form"; }
    @PostMapping("/courses") public String saveCourse(@Valid @ModelAttribute Course course, BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) return "course-form";
        try { courses.save(course); ra.addFlashAttribute("message","Course created."); return "redirect:/courses"; }
        catch (DataIntegrityViolationException ex) { model.addAttribute("error","Course code must be unique."); return "course-form"; }
    }
    @GetMapping("/courses/{id}/edit") public String editCourse(@PathVariable Long id, Model model) { model.addAttribute("course", courses.get(id)); return "course-edit"; }
    @PostMapping("/courses/{id}") public String updateCourse(@PathVariable Long id, @Valid @ModelAttribute Course course, BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) return "course-edit";
        try { Course c = courses.get(id); c.setCode(course.getCode()); c.setTitle(course.getTitle()); c.setInstructor(course.getInstructor()); courses.save(c); ra.addFlashAttribute("message","Course updated."); return "redirect:/courses"; }
        catch (DataIntegrityViolationException ex) { model.addAttribute("error","Course code must stay unique."); return "course-edit"; }
    }
}
