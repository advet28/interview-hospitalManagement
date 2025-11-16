package com.example.service.appointment;

import com.example.dto.AppointmentDto;
import com.example.entity.Appointment;

import java.util.List;

public interface AppointmentService {

    Appointment book(AppointmentDto dto);

    Appointment update(Long id, AppointmentDto dto);

    void cancel(Long id);

    Appointment getById(Long id);

    List<Appointment> getByPatient(Long patientId);

    List<Appointment> getByDoctor(Long doctorId);
}

