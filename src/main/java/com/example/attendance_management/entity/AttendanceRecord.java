package com.example.attendance_management.entity;

import jakarta.persistence.*;

@Entity
public class AttendanceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Student student;

    @ManyToOne
    private Subject subject;

    // 1 = present, 0 = absent
    private int present;

    public AttendanceRecord() {}

    public AttendanceRecord(Student student, Subject subject, int present) {
        this.student = student;
        this.subject = subject;
        this.present = present;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public int getPresent() { return present; }
    public void setPresent(int present) { this.present = present; }
}
