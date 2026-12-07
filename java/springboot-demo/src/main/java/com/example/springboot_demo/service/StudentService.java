package com.example.springboot_demo.service;

import com.example.springboot_demo.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    private Long nextId = 1L;

    public Student createStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null");
        }
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long Id) {
        if (Id == null) {
            throw new IllegalArgumentException("Id should not be null, you used getById without Id! Idiot!");
        }

        return students.stream().filter(stu -> stu.getId().equals(Id)).findFirst().orElse(null);
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        Student existingStudent = getStudentById(id);

        if (existingStudent == null) {
            return null;
        }

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());

        return existingStudent;
    }

    public boolean deleteStudent(Long id) {

        return students.removeIf(
                student -> student.getId().equals(id));
    }
}
