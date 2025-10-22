package com.mediapp.patient;

import com.mediapp.patient.dto.PatientResponse;
import com.mediapp.patient.model.Patient;

public class PatientMapperUtil
{
    public static PatientResponse toPatientResponse(Patient patient)
    {
        PatientResponse response = new PatientResponse();

        response.setNhsNumber(patient.getNhsNumber());
        response.setFirstName(patient.getFirstName());
        response.setLastName(patient.getLastName());
        response.setSex(patient.getSex());
        response.setMiddleNames(patient.getMiddleNames());
        response.setDateOfBirth(patient.getDateOfBirth());
        response.setHomeAddress(patient.getHomeAddress());
        response.setPhoneNumber(patient.getPhoneNumber());
        response.setEmailAddress(patient.getEmailAddress());

        return response;
    }

}
