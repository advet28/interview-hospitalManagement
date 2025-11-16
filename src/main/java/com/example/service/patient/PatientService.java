package com.example.service.patient;


import com.example.dto.PatientDto;
import com.example.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient register(PatientDto dto);

    Patient get(Long id);

    List<Patient> list();

    Patient update(Long id, PatientDto dto);

    void delete(Long id);
}

