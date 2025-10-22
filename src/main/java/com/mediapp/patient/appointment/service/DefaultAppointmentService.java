package com.mediapp.patient.appointment.service;

import com.mediapp.patient.appointment.Util;
import com.mediapp.patient.appointment.model.Appointment;
import com.mediapp.patient.appointment.model.AppointmentResponse;
import com.mediapp.patient.appointment.model.AppointmentStatus;
import com.mediapp.patient.appointment.repository.AppointmentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class DefaultAppointmentService implements AppointmentService
{
    final private AppointmentRepository appointmentRepository;

    public DefaultAppointmentService(AppointmentRepository appointmentRepository)
    {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public List<AppointmentResponse> findAppointmentsByNhsNumber(String nhsNumber)
    {
        List<Appointment> appointments = appointmentRepository.findByPatient_NhsNumber(nhsNumber);
        List<AppointmentResponse> responses = new ArrayList<>();
        for (Appointment appointment : appointments)
        {
            AppointmentResponse response = Util.toAppointmentResponse(appointment);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public AppointmentResponse getAppointmentById(UUID appointmentId)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + appointmentId));

        if (appointment.getStatus() == AppointmentStatus.RESCHEDULED)
        {
            return Util.toAppointmentResponse(appointment, appointment.getRescheduledTo());
        }

        return Util.toAppointmentResponse(appointment);
    }

    @Override
    public AppointmentResponse cancelAppointment(UUID appointmentId)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + appointmentId));

        appointment.setStatus(AppointmentStatus.CANCELLED);
        Appointment updatedAppointment = appointmentRepository.save(appointment);

        return Util.toAppointmentResponse(updatedAppointment);
    }

    @Override
    public AppointmentResponse requestReschedule(UUID appointmentId)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + appointmentId));

        // Logic to request reschedule, e.g., setting a status or notifying the patient
        appointment.setStatus(AppointmentStatus.RESCHEDULE_REQUESTED);
        Appointment updatedAppointment = appointmentRepository.save(appointment);

        return Util.toAppointmentResponse(updatedAppointment);
    }

    @Override
    public List<AppointmentResponse> searchAppointments(String nhsNumber, List<AppointmentStatus> statuses, LocalDate startDate, LocalDate endDate)
    {
        //Set defaults if date was not provided.
        LocalDateTime startDateTime = (startDate != null)
                ? startDate.atTime(0, 0)
                : LocalDateTime.of(1900, 1, 1, 0, 0, 0);

        LocalDateTime endDateTime = (endDate != null)
                ? endDate.atTime(23, 59)
                : LocalDateTime.of(2100, 12, 31, 23, 59, 59);



        if (startDateTime.isAfter(endDateTime))
        {
            throw new IllegalArgumentException("Start date cannot be after end date.");
        }

        statuses = (statuses != null && statuses.isEmpty()) ? null : statuses;
        List<Appointment> appointments = appointmentRepository.searchAppointments(nhsNumber, statuses, startDateTime, endDateTime);

        for (Appointment appointment : appointments)
        {
            Appointment rescheduledTo = null;
            // If the appointment is rescheduled, we need to fetch the rescheduled appointment details
            if (appointment.getRescheduledTo() != null)
            {
                rescheduledTo = appointmentRepository.findById(appointment.getRescheduledTo().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Rescheduled appointment not found with ID: " + appointment.getRescheduledTo().getId()));
            }
            appointment.setRescheduledTo(rescheduledTo);
        }

        if (appointments.isEmpty())
        {
            return new ArrayList<AppointmentResponse>();
        }

        List<AppointmentResponse> responses = new ArrayList<>();

        for (Appointment appointment : appointments)
        {
            AppointmentResponse response = Util.toAppointmentResponse(appointment, appointment.getRescheduledTo());
            responses.add(response);
        }
        return responses;
    }
}