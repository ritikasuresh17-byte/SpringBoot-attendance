package com.example.attendance_management;

import com.example.attendance_management.entity.Student;
import com.example.attendance_management.entity.Subject;
import com.example.attendance_management.entity.AttendanceRecord;
import com.example.attendance_management.repository.StudentRepository;
import com.example.attendance_management.repository.SubjectRepository;
import com.example.attendance_management.repository.AttendanceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AttendanceManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(AttendanceManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner run(StudentRepository studentRepo, SubjectRepository subjectRepo, AttendanceRepository attendanceRepo) {
        return args -> {
            // Create students
            Student s1 = new Student("Ritika", "ritika@example.com", "1234567890", "REG001");
            Student s2 = new Student("Anjali", "anjali@example.com", "9876543210", "REG002");

            studentRepo.save(s1);
            studentRepo.save(s2);

            // Create subjects
            Subject sub1 = new Subject("Mathematics", "MATH101");
            Subject sub2 = new Subject("Science", "SCI101");

            subjectRepo.save(sub1);
            subjectRepo.save(sub2);

            // Create attendance records
            AttendanceRecord a1 = new AttendanceRecord();
            a1.setStudent(s1);
            a1.setSubject(sub1);
            a1.setPresent(1); // 1 = present

            AttendanceRecord a2 = new AttendanceRecord();
            a2.setStudent(s2);
            a2.setSubject(sub2);
            a2.setPresent(0); // 0 = absent

            attendanceRepo.save(a1);
            attendanceRepo.save(a2);

            System.out.println("Sample data inserted successfully!");
        };
    }
}
