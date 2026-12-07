package com.example.springboot_demo.controller;

import com.example.springboot_demo.model.Student;
import com.example.springboot_demo.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{Id}")
    public Student getStudentById(@PathVariable Long Id) {
        return studentService.getStudentById(Id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        boolean deleted = studentService.deleteStudent(id);

        return deleted ? "Student deleted successfully"
                : "Student not found";
    }
}
