package com.mediapp.patient.web;


import com.mediapp.patient.dto.PatientResponse;
import com.mediapp.patient.service.PatientService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/patient")
public class PatientApiController
{
    private final PatientService patientService;

    public PatientApiController(PatientService patientService)
    {
        this.patientService = patientService;
    }

    @GetMapping("/{nhsNumber}")
    public ResponseEntity<PatientResponse> getPatientByNhsNumber(@PathVariable String nhsNumber)
    {
        PatientResponse patientResponse = patientService.getPatientByNhsNumber(nhsNumber);

        return new ResponseEntity<>(patientResponse, HttpStatusCode.valueOf(200));
    }

    /**
     * Updates a patient's details based on the provided NHS number and map with data.
     * The map should contain the fields to update as keys and their new values.
     * Any fields not provided will remain unchanged.
     * Any mandatory fields that are not provided will throw an error.
     * Any non-mandatory blank values in home address will overwrite the existing values.
     * @param nhsNumber The NHS number of the patient to update.
     * @param updates A JSON object containing the fields to update and their new values, with an object containing objects for the home address.
     * @return The updated Patient object as a Patient Response.
     */
    @PatchMapping("/{nhsNumber}/update")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable String nhsNumber, @RequestBody Map<String, Object> updates)
    {
        PatientResponse updatedPatient = patientService.updatePatient(nhsNumber, updates);
        return new ResponseEntity<>(updatedPatient, HttpStatusCode.valueOf(200));
    }
}
