package com.mediapp.patient.service;

import com.mediapp.patient.PatientMapperUtil;
import com.mediapp.patient.dto.PatientResponse;
import com.mediapp.patient.model.HomeAddress;
import com.mediapp.patient.model.Patient;
import com.mediapp.patient.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class DefaultPatientService implements PatientService
{
    private final PatientRepository patientRepository;

    public DefaultPatientService(PatientRepository patientRepository)
    {
        this.patientRepository = patientRepository;
    }

    @Override
    public PatientResponse getPatientByNhsNumber(String requestedNhsNumber)
    {
        Optional<Patient> optionalPatient = patientRepository.findByNhsNumber(requestedNhsNumber);
        if (optionalPatient.isEmpty())
        {
            throw new AccessDeniedException("Access to this NHS number is denied");
        }
        return PatientMapperUtil.toPatientResponse(optionalPatient.get());
    }

    /**
     * Updates a patient's details based on the provided NHS number and map with data.
     * The map should contain the fields to update as keys and their new values.
     * Any fields not provided will remain unchanged.
     * Any mandatory fields that are not provided will throw an error.
     * Any non-mandatory blank values in home address will overwrite the existing values.
     * @param nhsNumber The NHS number of the patient to update.
     * @param updates A map containing the fields to update and their new values.
     * @return The updated Patient object as a Patient Response.
     */
    @Override
    public PatientResponse updatePatient(String nhsNumber, Map<String, Object> updates)
    {
        Patient patient = patientRepository.findById(nhsNumber)
                .orElseThrow(() -> new EntityNotFoundException("Patient with NHS Number of " + nhsNumber + " not found"));

        // Update patient fields based on the provided map
        updates.forEach((key, value) ->
        {
            switch (key.toLowerCase())
            {
                case "emailaddress":
                    if (!(value instanceof String emailAddress)) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email address must be a string.");
                    }

                    emailAddress = emailAddress.trim();
                    if (emailAddress.isBlank()) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email address cannot be blank.");
                    }

                    // Optionally validate format using regex
                    if (!emailAddress.matches("^[\\w!#$%&'*+/=?`{|}~^.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email address is not a valid email address.");
                    }

                    patient.setEmailAddress(emailAddress);
                    break;
                case "phonenumber":
                    if (!(value instanceof String phoneNumber)) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number must be a string.");
                    }

                    phoneNumber = phoneNumber.trim();

                    String[] parts = phoneNumber.split(" ");

                    phoneNumber = String.join("", parts);

                    if (phoneNumber.isBlank()) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number cannot be blank.");
                    }

                    if (phoneNumber.length() != 11) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number must be 11 digits long.");
                    }

                    if (!phoneNumber.matches("\\d{11}"))
                    {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number must contain only digits.");
                    }

                    if (!phoneNumber.startsWith("0"))
                    {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number must start with 0.");
                    }

                    patient.setPhoneNumber(phoneNumber);
                    break;
                case "homeaddress":
                    if (value instanceof Map<?, ?>) {
                        @SuppressWarnings("unchecked") // Safe due to instanceof check
                        Map<String, Object> addressMap = (Map<String, Object>) value;
                        // Safe to use

                        HomeAddress newAddress = new HomeAddress();
                        newAddress.setBuilding((String) addressMap.get("building"));
                        newAddress.setStreetName((String) addressMap.get("streetname"));
                        newAddress.setTownName((String) addressMap.get("townname"));
                        newAddress.setCountyName((String) addressMap.get("countyname"));
                        newAddress.setPostcode((String) addressMap.get("postcode"));
                        patient.setHomeAddress(newAddress);
                    }
                    else
                    {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Home address isn't a JSON object.");
                    }
                    break;
                default:
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown field: " + key);
            }
        });

        return PatientMapperUtil.toPatientResponse(patientRepository.save(patient));
    }
}
