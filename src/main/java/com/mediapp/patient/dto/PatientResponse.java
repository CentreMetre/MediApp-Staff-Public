package com.mediapp.patient.dto;

import com.mediapp.patient.model.HomeAddress;
import com.mediapp.patient.model.Sex;
import java.time.LocalDate;

public class PatientResponse
{
    /**
     * The NHS number of the patient.
     */
    private String nhsNumber; // effectively the username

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

    public Sex getSex()
    {
        return sex;
    }

    public void setSex(Sex sex)
    {
        this.sex = sex;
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
}
