package com.example.attendance_management.service;

import com.example.attendance_management.entity.Subject;
import com.example.attendance_management.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public Subject save(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Override
    public List<Subject> getAll() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject getById(Long id) {
        Optional<Subject> subject = subjectRepository.findById(id);
        return subject.orElse(null);
    }

    @Override
    public Subject update(Long id, Subject subject) {
        Optional<Subject> existingSubject = subjectRepository.findById(id);
        if (existingSubject.isPresent()) {
            Subject s = existingSubject.get();
            s.setName(subject.getName());
            s.setCode(subject.getCode());
            return subjectRepository.save(s);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        subjectRepository.deleteById(id);
    }
}
