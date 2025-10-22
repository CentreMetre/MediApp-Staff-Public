package com.mediapp.patient.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * The Patient class represents a patient in the database exactly.
 */
@Entity
@Table(name = "patients")
public class Patient
{
    /**
     * The NHS number of the patient.
     */
    @Id
    private String nhsNumber;

    /**
     * The patient's first name
     */
    private String firstName;

    /**
     * The patient's last name
     */
    private String lastName;

    /**
     * The {@link Sex} of the patient
     */
    @Enumerated(EnumType.STRING)
    private Sex sex;

    /**
     * The middle names of a patient if they have any, seperated by spaces. Empty String if none.
     */
    private String middleNames = "";

    /**
     * The patient's date of birth
     */
    private LocalDate dateOfBirth;

    /**
     * The home address of the patient.
     */
    private HomeAddress homeAddress;

    /**
     * The phone number of the patient.
     */
    private String phoneNumber;

    /**
     * The email address of the patient.
     */
    private String emailAddress;

    /**
     * The patients account password. To be stored SECURELY ONLY!
     * Generated automatically by the system. Can be changed by the user after account creation.
     */
    private String password; //Stored securely

    /**
     * A flag to indicate whether the user must update their password on next login attempt.
     */
    private boolean mustUpdatePassword;

    @Enumerated(EnumType.STRING)
    private DomainRole domainRole = DomainRole.PATIENT;

    /**
     * Permissions: used for access control.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Permissions> permissions = new HashSet<>();

    public String getNhsNumber()
    {
        return nhsNumber;
    }

    public void setNhsNumber(String nhsNumber)
    {
        this.nhsNumber = nhsNumber;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public String getMiddleNames()
    {
        return middleNames;
    }

    public void setMiddleNames(String middleNames)
    {
        this.middleNames = middleNames;
    }

    public LocalDate getDateOfBirth()
    {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth)
    {
        this.dateOfBirth = dateOfBirth;
    }

    public HomeAddress getHomeAddress()
    {
        return homeAddress;
    }

    public void setHomeAddress(HomeAddress homeAddress)
    {
        this.homeAddress = homeAddress;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }

    public String getEmailAddress()
    {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress)
    {
        this.emailAddress = emailAddress;
    }

    public String getPassword()
    {
        return password;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }

    public Sex getSex()
    {
        return sex;
    }

    public void setSex(Sex sex)
    {
        this.sex = sex;
    }

    public boolean mustUpdatePassword()
    {
        return mustUpdatePassword;
    }

    public void setMustUpdatePassword(boolean mustUpdatePassword)
    {
        this.mustUpdatePassword = mustUpdatePassword;
    }

    public DomainRole getDomainRole()
    {
        return domainRole;
    }

    public void setDomainRole(DomainRole domainRole)
    {
        this.domainRole = domainRole;
    }

    public Set<Permissions> getPermissions()
    {
        return permissions;
    }

    public void setPermissions(Set<Permissions> permissions)
    {
        this.permissions = permissions;
    }
}
