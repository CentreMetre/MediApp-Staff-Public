package com.mediapp.patient.security;

import com.mediapp.patient.model.Patient;
import com.mediapp.patient.model.Permissions;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;

public class PatientUserDetails implements UserDetails
{
    private final Patient patient;
    private final Set<GrantedAuthority> authorities;

    public PatientUserDetails(Patient patient, Set<GrantedAuthority> authorities)
    {
        this.patient = patient;
        this.authorities = authorities;
    }

    public Patient getPatient()
    {
        return patient;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities()
    {
        return authorities;
    }

    public Set<Permissions> getPermissions() {
        return patient.getPermissions();
    }

    @Override
    public String getPassword()
    {
        return patient.getPassword();
    }

    @Override
    public String getUsername()
    {
        return patient.getEmailAddress();
    }

    public String getFirstName()
    {
        return patient.getFirstName();
    }

    public String getMiddleNames()
    {
        return patient.getMiddleNames();
    }

    public String getLastName()
    {
        return patient.getLastName();
    }

    public String getNhsNumber()
    {
        return patient.getNhsNumber();
    }

    @Override
    public boolean isEnabled()
    {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired()
    {
        return true;
    }

    @Override
    public boolean isAccountNonLocked()
    {
        return true;
    }

    @Override
    public boolean isAccountNonExpired()
    {
        return true;
    }
}
