package com.example.controller;

import com.example.dto.AppointmentDto;
import com.example.entity.Appointment;

import com.example.service.appointment.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // =============================================================
    // 1. BOOK APPOINTMENT
    // =============================================================
    @PostMapping("/book")
    public ResponseEntity<Appointment> bookAppointment(
            @Valid @RequestBody AppointmentDto dto) {

        Appointment saved = appointmentService.book(dto);
        return ResponseEntity.status(201).body(saved);
    }

    // =============================================================
    // 2. UPDATE APPOINTMENT
    // =============================================================
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable Long id,
            @Valid @RequestBody AppointmentDto dto) {

        Appointment updated = appointmentService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    // =============================================================
    // 3. CANCEL APPOINTMENT
    // =============================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelAppointment(@PathVariable Long id) {

        appointmentService.cancel(id);
        return ResponseEntity.ok("Appointment cancelled successfully");
    }

    // =============================================================
    // 4. GET APPOINTMENT BY ID
    // =============================================================
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {

        Appointment appointment = appointmentService.getById(id);
        return ResponseEntity.ok(appointment);
    }

    // =============================================================
    // 5. GET ALL APPOINTMENTS OF A PATIENT
    // =============================================================
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByPatient(
            @PathVariable Long patientId) {

        return ResponseEntity.ok(appointmentService.getByPatient(patientId));
    }

    // =============================================================
    // 6. GET ALL APPOINTMENTS OF A DOCTOR
    // =============================================================
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByDoctor(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(appointmentService.getByDoctor(doctorId));
    }
}

