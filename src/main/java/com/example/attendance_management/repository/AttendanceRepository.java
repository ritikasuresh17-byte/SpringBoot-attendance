package com.example.attendance_management.repository;

import com.example.attendance_management.entity.AttendanceRecord;
import com.example.attendance_management.entity.Student;
import com.example.attendance_management.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
    List<AttendanceRecord> findByStudent(Student student);
    List<AttendanceRecord> findBySubject(Subject subject);
}