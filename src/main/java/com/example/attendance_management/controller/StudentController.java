package com.example.attendance_management.controller;

import com.example.attendance_management.entity.Student;
import com.example.attendance_management.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentServiceImpl studentService;

    // CREATE
    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return studentService.save(student);
    }

    // READ ALL
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.update(id, student);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.delete(id);
        return "Deleted student with ID: " + id;
    }
}
