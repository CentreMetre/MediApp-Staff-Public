package com.mediapp.patient.repository;

import com.mediapp.patient.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, String>
{
    Optional<Patient> findByNhsNumber(String nhsNumber);

    Optional<Patient> findByEmailAddress(String emailAddress);
}
