package com.example.attendance_management.service;

import com.example.attendance_management.entity.Student;
import com.example.attendance_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student getById(Long id) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        return studentOpt.orElse(null);
    }

    @Override
    public Student update(Long id, Student student) {
        Optional<Student> existingStudentOpt = studentRepository.findById(id);
        if (existingStudentOpt.isPresent()) {
            Student existingStudent = existingStudentOpt.get();
            existingStudent.setName(student.getName());
            existingStudent.setRegId(student.getRegId());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setPhone(student.getPhone());
            // Add other fields if necessary
            return studentRepository.save(existingStudent);
        }
        return null; // or throw exception
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }
}
