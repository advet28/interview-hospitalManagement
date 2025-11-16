package com.example.repository;

import com.example.entity.Appointment;
import com.example.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Check if doctor already has an appointment at the same time
    boolean existsByDoctor_IdAndAppointmentTime(Long doctorId, LocalDateTime appointmentTime);

    // List all appointments of a doctor between two times (optional)
    List<Appointment> findByDoctorAndAppointmentTimeBetween(
            Doctor doctor,
            LocalDateTime start,
            LocalDateTime end
    );

    // All appointments of a doctor
    List<Appointment> findByDoctor_Id(Long doctorId);

    // All appointments of a patient
    List<Appointment> findByPatient_Id(Long patientId);
}
