package com.example.attendance_management.repository;

import com.example.attendance_management.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

    // Search by unique facultyId
    Optional<Faculty> findByFacultyId(String facultyId);
}
