package com.example.attendance_management.service;

import com.example.attendance_management.entity.AttendanceRecord;
import com.example.attendance_management.entity.Student;
import com.example.attendance_management.entity.Subject;

import java.util.List;

public interface AttendanceService {

    AttendanceRecord save(AttendanceRecord attendanceRecord);

    List<AttendanceRecord> getAll();

    AttendanceRecord getById(Long id);

    AttendanceRecord update(Long id, AttendanceRecord attendanceRecord);

    void delete(Long id);

    // Extra methods for convenience
    List<AttendanceRecord> getByStudent(Student student);

    List<AttendanceRecord> getBySubject(Subject subject);

    boolean isPresent(Long id); // check if attendance is present (1) or absent (0)
}

