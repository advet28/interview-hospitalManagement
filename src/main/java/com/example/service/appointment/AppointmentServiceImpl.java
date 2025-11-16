package com.example.service.appointment;

import com.example.dto.AppointmentDto;
import com.example.entity.Appointment;
import com.example.entity.Doctor;
import com.example.entity.Patient;
import com.example.exception.BadRequestException;
import com.example.exception.NotFoundException;
import com.example.repository.AppointmentRepository;
import com.example.repository.DoctorRepository;
import com.example.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepo;

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    // =====================================================================
    // BOOK APPOINTMENT
    // =====================================================================
    @Override
    public Appointment book(AppointmentDto dto) {

        Patient patient = patientRepo.findById(dto.getPatientId())
                .orElseThrow(() -> new NotFoundException("Patient not found"));

        Doctor doctor = doctorRepo.findById(dto.getDoctorId())
                .orElseThrow(() -> new NotFoundException("Doctor not found"));

        // Check doctor availability flag
        if (!doctor.isAvailable()) {
            throw new BadRequestException("Doctor is not available today");
        }

        // Check time conflict
        boolean conflict = appointmentRepo.existsByDoctor_IdAndAppointmentTime(
                dto.getDoctorId(), dto.getAppointmentTime()
        );

        if (conflict) {
            throw new BadRequestException("Doctor already has an appointment at this time");
        }

        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentTime(dto.getAppointmentTime())
                .status("BOOKED")
                .build();

        return appointmentRepo.save(appointment);
    }

    // =====================================================================
    // UPDATE APPOINTMENT TIME
    // =====================================================================
    @Override
    public Appointment update(Long id, AppointmentDto dto) {

        Appointment existing = appointmentRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found"));

        // Conflict check except for this appointment itself
        boolean conflict = appointmentRepo.existsByDoctor_IdAndAppointmentTime(
                dto.getDoctorId(),
                dto.getAppointmentTime()
        );

        if (conflict && !existing.getId().equals(id)) {
            throw new BadRequestException("Doctor has another appointment at this time");
        }

        existing.setAppointmentTime(dto.getAppointmentTime());
        return appointmentRepo.save(existing);
    }

    // =====================================================================
    // CANCEL APPOINTMENT
    // =====================================================================
    @Override
    public void cancel(Long id) {

        Appointment appointment = appointmentRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found"));

        appointment.setStatus("CANCELLED");
        appointmentRepo.save(appointment);
    }

    // =====================================================================
    // GET APPOINTMENT BY ID
    // =====================================================================
    @Override
    public Appointment getById(Long id) {
        return appointmentRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found"));
    }

    // =====================================================================
    // GET APPOINTMENTS FOR PATIENT
    // =====================================================================
    @Override
    public List<Appointment> getByPatient(Long patientId) {
        return appointmentRepo.findByPatient_Id(patientId);
    }

    // =====================================================================
    // GET APPOINTMENTS FOR DOCTOR
    // =====================================================================
    @Override
    public List<Appointment> getByDoctor(Long doctorId) {
        return appointmentRepo.findByDoctor_Id(doctorId);
    }
}
