package com.example.attendance_management.service;

import com.example.attendance_management.entity.Subject;
import java.util.List;

public interface SubjectService {
    Subject save(Subject subject);
    List<Subject> getAll();
    Subject getById(Long id);
    Subject update(Long id, Subject subject);
    void delete(Long id);
}
