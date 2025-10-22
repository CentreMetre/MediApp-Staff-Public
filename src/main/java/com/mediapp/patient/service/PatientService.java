package com.mediapp.patient.service;

import com.mediapp.patient.dto.PatientResponse;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.Map;

public interface PatientService
{
    @PreAuthorize("#requestedNhsNumber == authentication.principal.nhsNumber")
    PatientResponse getPatientByNhsNumber(String requestedNhsNumber);

    @PreAuthorize("#nhsNumber == authentication.principal.nhsNumber and hasAuthority('CAN_UPDATE_PATIENTS')")
    PatientResponse updatePatient(String nhsNumber, Map<String, Object> patientResponse);
}
