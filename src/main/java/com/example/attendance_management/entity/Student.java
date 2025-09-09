package com.example.attendance_management.entity;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String regId;

    public Student() {}

    public Student(String name, String email, String phone, String regId) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.regId = regId;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }     // ✅ must have
    public String getPhone() { return phone; }     // ✅ must have
    public String getRegId() { return regId; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRegId(String regId) { this.regId = regId; }
}
