package com.example.attendance_management.service;

import com.example.attendance_management.entity.Student;
import java.util.List;

public interface StudentService {

    // Save a new student
    Student save(Student student);

    // Get all students
    List<Student> getAll();

    // Get a student by ID
    Student getById(Long id);

    // Update an existing student
    Student update(Long id, Student student);

    // Delete a student by ID
    void delete(Long id);
}
