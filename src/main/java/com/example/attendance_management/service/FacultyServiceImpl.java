package com.example.attendance_management.service;

import com.example.attendance_management.entity.Faculty;
import com.example.attendance_management.repository.FacultyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyServiceImpl implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public Faculty save(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    @Override
    public List<Faculty> getAll() {
        return facultyRepository.findAll();
    }

    @Override
    public Faculty getById(Long id) {
        return facultyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Faculty not found with id " + id));
    }

    @Override
    public Faculty update(Long id, Faculty faculty) {
        Faculty existing = getById(id);
        existing.setName(faculty.getName());
        existing.setDepartment(faculty.getDepartment());
        existing.setEmail(faculty.getEmail());
        return facultyRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        facultyRepository.deleteById(id);
    }
}

