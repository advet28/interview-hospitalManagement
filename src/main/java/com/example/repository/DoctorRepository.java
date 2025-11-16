package com.example.repository;

import com.example.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // Find doctor by exact name
    Optional<Doctor> findByName(String name);

    // Optional: find by phone
    Optional<Doctor> findByPhone(String phone);
}
