package com.mediapp.patient.appointment.service;

import com.mediapp.patient.appointment.model.Appointment;
import com.mediapp.patient.appointment.model.*;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.access.prepost.PreAuthorize;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentService
{
    /**
     * Takes a patient object, returns all appointments with that patients NHS number.
     * @param nhsNumber The patient whose appointments to get.
     * @return A list of appointments.
     */
    @PreAuthorize("#nhsNumber == authentication.principal.nhsNumber")
    List<AppointmentResponse> findAppointmentsByNhsNumber(String nhsNumber);

    AppointmentResponse getAppointmentById(UUID appointmentId);

    /**
     * Sets the {@link Appointment#getStatus} to CANCELLED.
     * @param appointmentId The ID of the appointment to mark as cancelled
     * @return The cancelled appointment.
     */
    @PreAuthorize("@appointmentSecurity.isAppointmentOwnedByUser(#appointmentId, authentication.principal.nhsNumber)" +
            "and hasAuthority('CAN_UPDATE_APPOINTMENTS')")
    AppointmentResponse cancelAppointment(UUID appointmentId);

    /**
     * Sets the {@link Appointment#getStatus} to {@link AppointmentStatus#RESCHEDULE_REQUESTED}.
     * @param appointmentId The ID of the appointment to mark as reschedule requested.
     * @return The appointment with the Appointment.status set to RESCHEDULE_REQUESTED.
     */
    @PreAuthorize("@appointmentSecurity.isAppointmentOwnedByUser(#appointmentId, authentication.principal.nhsNumber)" +
            "and hasAuthority('CAN_UPDATE_APPOINTMENTS')")
    AppointmentResponse requestReschedule(UUID appointmentId);

    @PreAuthorize("#nhsNumber == authentication.principal.nhsNumber and hasAuthority('CAN_READ_APPOINTMENTS')")
    List<AppointmentResponse> searchAppointments(
            String nhsNumber,
            List<AppointmentStatus> statuses,
            LocalDate startDate,
            LocalDate endDate
    );
}
