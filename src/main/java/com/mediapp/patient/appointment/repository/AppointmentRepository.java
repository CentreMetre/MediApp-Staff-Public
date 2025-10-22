package com.mediapp.patient.appointment.repository;

import com.mediapp.patient.appointment.model.Appointment;
import com.mediapp.patient.appointment.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID>
{
    /**
     * Finds all appointments for a patient with a specific NHS number.
     * @param nhsNumber The NHS number of the patient.
     * @return A list of all appointments with that NHS number.
     */
    List<Appointment> findByPatient_NhsNumber(String nhsNumber);

    /**
     * Finds all appointments for a patient with a specific NHS number and appointment status.
     * @param nhsNumber The NHS number of the patient.
     * @param appointmentStatus The {@link AppointmentStatus} of the appointment to filter by.
     * @return A list of all appointments with that NHS number and appointment status.
     */
    List<Appointment> findByPatient_NhsNumberAndStatus(String nhsNumber, AppointmentStatus appointmentStatus);

    @Query("""
    SELECT a FROM Appointment a
    WHERE a.patient.nhsNumber = :nhsNumber
      AND (:statuses IS NULL OR a.status IN :statuses)
      AND (a.dateTime >= :startDate)
      AND (a.dateTime <= :endDate)
    """)
    List<Appointment> searchAppointments(
            @Param("nhsNumber") String nhsNumber,
            @Param("statuses") List<AppointmentStatus> statuses,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );


}
