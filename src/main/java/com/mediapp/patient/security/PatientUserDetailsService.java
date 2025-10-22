package com.mediapp.patient.security;

import com.mediapp.patient.model.Patient;
import com.mediapp.patient.repository.PatientRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class PatientUserDetailsService implements UserDetailsService
{
    private final PatientRepository patientRepository;

    public PatientUserDetailsService(PatientRepository patientRepository)
    {
        this.patientRepository = patientRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
    {
        Patient patient = patientRepository.findByEmailAddress(email)
                .orElseThrow(() -> new UsernameNotFoundException("Patient with email " + email + " not found"));

        Set<GrantedAuthority> authorities = new HashSet<>();

        // Add DomainRole as ROLE_ prefix (standard Spring Security convention)
        authorities.add(new SimpleGrantedAuthority("ROLE_" + patient.getDomainRole().name()));

        // Add Permissions as authorities
        patient.getPermissions().forEach(permission ->
        {
            authorities.add(new SimpleGrantedAuthority(permission.name()));
        });

        return new PatientUserDetails(patient, authorities);
    }
}
