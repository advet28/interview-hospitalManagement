package com.example.service.doctor;

import com.example.dto.DoctorDto;
import com.example.entity.Doctor;

import java.time.LocalDateTime;
import java.util.List;

public interface DoctorService {

    Doctor register(DoctorDto dto);

    List<Doctor> getAll();

    Doctor getByName(String name);

    Doctor getById(Long id);

    Doctor update(Long id, DoctorDto dto);

    void delete(Long id);

    boolean isAvailable(Long doctorId, LocalDateTime time);

}

