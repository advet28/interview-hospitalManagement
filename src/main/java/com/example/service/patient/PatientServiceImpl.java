package com.example.service.patient;

import com.example.dto.PatientDto;
import com.example.entity.Patient;
import com.example.exception.BadRequestException;
import com.example.exception.NotFoundException;
import com.example.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repo;

    public PatientServiceImpl(PatientRepository repo) {
        this.repo = repo;
    }

    @Override
    public Patient register(PatientDto dto) {
        repo.findByEmail(dto.getEmail()).ifPresent(existing -> {
            throw new BadRequestException("Email already registered");
        });

        Patient p = Patient.builder()
                .phone(dto.getPhone())
                .name(dto.getName())
                .email(dto.getEmail())
                .createdAt(LocalDateTime.now())
                .build();

        return repo.save(p);
    }

    @Override
    public Patient get(Long id) {
            return repo.findById(id)
                    .orElseThrow(() -> new NotFoundException("Patient not found with id: " + id));
    }

    @Override
    public List<Patient> list() {
        return repo.findAll();
    }

    @Override
    public Patient update(Long id, PatientDto dto) {
        Patient existing = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found with id: " + id));

        repo.findByEmail(dto.getEmail()).ifPresent(p -> {
            if (!p.getId().equals(id)) {  // prevent conflict with same user
                throw new BadRequestException("Email already in use by another patient");
            }
        });

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());

        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        Patient p = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found with id: " + id));

        repo.delete(p);
    }
}
