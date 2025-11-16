package com.example.service.doctor;

import com.example.dto.DoctorDto;
import com.example.entity.Doctor;
import com.example.exception.BadRequestException;
import com.example.exception.NotFoundException;
import com.example.repository.AppointmentRepository;
import com.example.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository repo;

    @Autowired
    private AppointmentRepository appointmentRepo;

    // =========================================================
    // 1. REGISTER A NEW DOCTOR
    // =========================================================
    @Override
    public Doctor register(DoctorDto dto) {

        // Optional: check duplicate name or email in future
        repo.findByName(dto.getName()).ifPresent(existing -> {
            throw new BadRequestException("Doctor with this name already exists");
        });

        Doctor doctor = Doctor.builder()
                .name(dto.getName())
                .specialization(dto.getSpecialization())
                .phone(dto.getPhone())
                .available(dto.isAvailable())
                .build();

        return repo.save(doctor);
    }

    // =========================================================
    // 2. GET ALL DOCTORS
    // =========================================================
    @Override
    public List<Doctor> getAll() {
        return repo.findAll();
    }

    // =========================================================
    // 3. GET DOCTOR BY ID
    // =========================================================
    @Override
    public Doctor getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found with id: " + id));
    }

    // =========================================================
    // 4. GET DOCTOR BY NAME
    // =========================================================
    @Override
    public Doctor getByName(String name) {
        return repo.findByName(name)
                .orElseThrow(() -> new NotFoundException("Doctor not found with name: " + name));
    }

    // =========================================================
    // 5. UPDATE DOCTOR
    // =========================================================
    @Override
    public Doctor update(Long id, DoctorDto dto) {

        Doctor existing = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found with id: " + id));

        // Check duplicate name for other doctors
        repo.findByName(dto.getName()).ifPresent(doc -> {
            if (!doc.getId().equals(id)) {
                throw new BadRequestException("Another doctor already has this name");
            }
        });

        existing.setName(dto.getName());
        existing.setSpecialization(dto.getSpecialization());
        existing.setPhone(dto.getPhone());
        existing.setAvailable(dto.isAvailable());

        return repo.save(existing);
    }

    // =========================================================
    // 6. DELETE DOCTOR
    // =========================================================
    @Override
    public void delete(Long id) {
        Doctor doctor = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found with id: " + id));

        repo.delete(doctor);
    }

    @Override
    public boolean isAvailable(Long doctorId, LocalDateTime time) {

        // 1. Check doctor exists
        Doctor doctor = repo.findById(doctorId)
                .orElseThrow(() -> new NotFoundException("Doctor not found with id: " + doctorId));

        // 2. Check doctor's availability flag
        if (!doctor.isAvailable()) {
            return false;
        }

        // 3. Check appointment conflict at the given time
        boolean conflict = appointmentRepo.existsByDoctor_IdAndAppointmentTime(doctorId, time);

        // If conflict exists → doctor is NOT available
        return !conflict;
    }

}
