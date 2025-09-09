package com.example.attendance_management.controller;

import com.example.attendance_management.entity.AttendanceRecord;
import com.example.attendance_management.entity.Student;
import com.example.attendance_management.entity.Subject;
import com.example.attendance_management.service.AttendanceService;
import com.example.attendance_management.service.StudentService;
import com.example.attendance_management.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectService subjectService;

    // Add new attendance record
    @PostMapping("/add")
    public ResponseEntity<AttendanceRecord> addAttendance(@RequestParam Long studentId,
                                                          @RequestParam Long subjectId,
                                                          @RequestParam int present) {
        Student student = studentService.getById(studentId);
        Subject subject = subjectService.getById(subjectId);
        if (student == null || subject == null) {
            return ResponseEntity.badRequest().build();
        }

        AttendanceRecord record = new AttendanceRecord(student, subject, present);
        AttendanceRecord saved = attendanceService.save(record);
        return ResponseEntity.ok(saved);
    }

    // Get all attendance records
    @GetMapping("/all")
    public ResponseEntity<List<AttendanceRecord>> getAll() {
        return ResponseEntity.ok(attendanceService.getAll());
    }

    // Get attendance by ID
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceRecord> getById(@PathVariable Long id) {
        AttendanceRecord record = attendanceService.getById(id);
        if (record == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(record);
    }

    // Update attendance
    @PutMapping("/update/{id}")
    public ResponseEntity<AttendanceRecord> update(@PathVariable Long id,
                                                   @RequestParam Long studentId,
                                                   @RequestParam Long subjectId,
                                                   @RequestParam int present) {
        Student student = studentService.getById(studentId);
        Subject subject = subjectService.getById(subjectId);
        if (student == null || subject == null) return ResponseEntity.badRequest().build();

        AttendanceRecord updatedRecord = new AttendanceRecord(student, subject, present);
        AttendanceRecord updated = attendanceService.update(id, updatedRecord);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    // Delete attendance
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        attendanceService.delete(id);
        return ResponseEntity.ok().build();
    }

    // Get attendance by student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AttendanceRecord>> getByStudent(@PathVariable Long studentId) {
        Student student = studentService.getById(studentId);
        if (student == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(attendanceService.getByStudent(student));
    }

    // Get attendance by subject
    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<AttendanceRecord>> getBySubject(@PathVariable Long subjectId) {
        Subject subject = subjectService.getById(subjectId);
        if (subject == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(attendanceService.getBySubject(subject));
    }

    // Check if a record is present
    @GetMapping("/isPresent/{id}")
    public ResponseEntity<Boolean> isPresent(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.isPresent(id));
    }
}
