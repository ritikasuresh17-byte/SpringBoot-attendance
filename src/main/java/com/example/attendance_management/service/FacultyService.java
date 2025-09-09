package com.example.attendance_management.service;

import com.example.attendance_management.entity.Faculty;
import java.util.List;

public interface FacultyService {
    Faculty save(Faculty faculty);
    List<Faculty> getAll();
    Faculty getById(Long id);
    Faculty update(Long id, Faculty faculty);
    void delete(Long id);
}
