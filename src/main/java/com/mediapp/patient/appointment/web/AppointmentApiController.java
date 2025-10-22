package com.mediapp.patient.appointment.web;

import com.mediapp.patient.appointment.model.AppointmentResponse;
import com.mediapp.patient.appointment.model.AppointmentStatus;
import com.mediapp.patient.appointment.service.AppointmentService;
import com.mediapp.patient.config.GlobalExceptionHandler;
import com.mediapp.patient.security.PatientUserDetails;
import io.micrometer.observation.GlobalObservationConvention;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentApiController
{
    Logger logger = LoggerFactory.getLogger(AppointmentApiController.class);

    private final AppointmentService appointmentService;

    public AppointmentApiController(AppointmentService appointmentService)
    {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<AppointmentResponse>> getAllAppointments(@AuthenticationPrincipal PatientUserDetails patientDetails)
    {
        String nhsNumber = patientDetails.getNhsNumber();
        List<AppointmentResponse> appointments = appointmentService.findAppointmentsByNhsNumber(nhsNumber);
        return new ResponseEntity<>(appointments, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/search")
    public ResponseEntity<List<AppointmentResponse>> searchAppointments(
            @RequestParam(value = "status", required = false) List<AppointmentStatus> statuses,
            @RequestParam(value = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(value = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @AuthenticationPrincipal PatientUserDetails patientDetails
            )
    {
        logger.debug("Searching appointments with statuses: {}, startDate: {}, endDate: {}", statuses, startDate, endDate);
        String nhsNumber = patientDetails.getNhsNumber();
        List<AppointmentResponse> appointments = appointmentService.searchAppointments(nhsNumber, statuses, startDate, endDate);
        return new ResponseEntity<>(appointments, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/{appointmentId}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(@PathVariable UUID appointmentId, @AuthenticationPrincipal PatientUserDetails patientDetails)
    {
        AppointmentResponse appointment = appointmentService.getAppointmentById(appointmentId);
        if (appointment == null) {
            return new ResponseEntity<>(HttpStatusCode.valueOf(404));
        }
        return new ResponseEntity<>(appointment, HttpStatusCode.valueOf(200));
    }

    @PatchMapping("/{appointmentId}/cancel")
    public ResponseEntity<AppointmentResponse> cancelAppointment(@AuthenticationPrincipal PatientUserDetails patientDetails, @PathVariable UUID appointmentId)
    {
        logger.info("Cancelling appointment with ID: {}", appointmentId);
        AppointmentResponse cancelledAppointment = appointmentService.cancelAppointment(appointmentId);
        return new ResponseEntity<>(cancelledAppointment, HttpStatusCode.valueOf(200));
    }

    @PatchMapping("/{appointmentId}/reschedule")
    public ResponseEntity<AppointmentResponse> requestReschedule(@PathVariable UUID appointmentId, @AuthenticationPrincipal PatientUserDetails patientDetails)
    {
        logger.info("Rescheduling appointment with ID: {}", appointmentId);
        AppointmentResponse appointmentResponse = appointmentService.requestReschedule(appointmentId);
        return new ResponseEntity<>(appointmentResponse, HttpStatusCode.valueOf(200));
    }
}
