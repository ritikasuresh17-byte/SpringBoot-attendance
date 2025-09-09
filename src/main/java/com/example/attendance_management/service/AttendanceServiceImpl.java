package com.example.attendance_management.service;

import com.example.attendance_management.entity.AttendanceRecord;
import com.example.attendance_management.entity.Student;
import com.example.attendance_management.entity.Subject;
import com.example.attendance_management.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Override
    public AttendanceRecord save(AttendanceRecord attendanceRecord) {
        return attendanceRepository.save(attendanceRecord);
    }

    @Override
    public List<AttendanceRecord> getAll() {
        return attendanceRepository.findAll();
    }

    @Override
    public AttendanceRecord getById(Long id) {
        Optional<AttendanceRecord> record = attendanceRepository.findById(id);
        return record.orElse(null);
    }

    @Override
    public AttendanceRecord update(Long id, AttendanceRecord updatedRecord) {
        AttendanceRecord record = getById(id);
        if (record != null) {
            record.setStudent(updatedRecord.getStudent());
            record.setSubject(updatedRecord.getSubject());
            record.setPresent(updatedRecord.getPresent());
            return attendanceRepository.save(record);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        attendanceRepository.deleteById(id);
    }

    @Override
    public List<AttendanceRecord> getByStudent(Student student) {
        return attendanceRepository.findByStudent(student);
    }

    @Override
    public List<AttendanceRecord> getBySubject(Subject subject) {
        return attendanceRepository.findBySubject(subject);
    }

    @Override
    public boolean isPresent(Long id) {
        AttendanceRecord record = getById(id);
        if (record != null) {
            return record.getPresent() == 1;
        }
        return false;
    }
}
