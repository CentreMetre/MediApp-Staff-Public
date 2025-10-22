package com.mediapp.patient.appointment.security;

import com.mediapp.patient.appointment.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("appointmentSecurity")
public class AppointmentSecurity
{
    private final AppointmentRepository appointmentRepository;

    public AppointmentSecurity(AppointmentRepository appointmentRepository)
    {
        this.appointmentRepository = appointmentRepository;
    }

    public boolean isAppointmentOwnedByUser(UUID appointmentId, String nhsNumber)
    {
        return appointmentRepository.findById(appointmentId)
                .map(appointment -> appointment.getPatient().getNhsNumber().equals(nhsNumber))
                .orElse(false);
    }
}
