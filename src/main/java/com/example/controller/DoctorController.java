package com.example.controller;

import com.example.dto.DoctorDto;
import com.example.entity.Doctor;

import com.example.service.doctor.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // =======================================================
    // 1. REGISTER DOCTOR
    // =======================================================
    @PostMapping("/register")
    public ResponseEntity<Doctor> register(@Valid @RequestBody DoctorDto dto) {
        Doctor saved = doctorService.register(dto);
        return ResponseEntity.status(201).body(saved);
    }

    // =======================================================
    // 2. GET ALL DOCTORS
    // =======================================================
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAll());
    }

    // =======================================================
    // 3. GET DOCTOR BY ID
    // =======================================================
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getById(id));
    }

    // =======================================================
    // 4. GET DOCTOR BY NAME
    // =======================================================
    @GetMapping("/name/{name}")
    public ResponseEntity<Doctor> getByName(@PathVariable String name) {
        return ResponseEntity.ok(doctorService.getByName(name));
    }

    // =======================================================
    // 5. UPDATE DOCTOR
    // =======================================================
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorDto dto) {

        return ResponseEntity.ok(doctorService.update(id, dto));
    }

    // =======================================================
    // 6. DELETE DOCTOR
    // =======================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.ok("Doctor deleted successfully");
    }

    @GetMapping("/{id}/availability")
    public ResponseEntity<Boolean> checkAvailability(
            @PathVariable Long id,
            @RequestParam("time") LocalDateTime time
    ) {
        boolean available = doctorService.isAvailable(id, time);
        return ResponseEntity.ok(available);
    }

}

