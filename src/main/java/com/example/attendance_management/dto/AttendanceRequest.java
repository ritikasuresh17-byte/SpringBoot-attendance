package com.example.attendance_management.dto;
import lombok.*;
import java.time.LocalDate;

@Data
public class AttendanceRequest {
    private String regId;
    private Long subjectId;
    private LocalDate date;
    private boolean present;
}
