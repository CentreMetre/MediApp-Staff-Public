package com.mediapp.patient.model;

/**
 * Enum representing permissions granted to users, including staff and patients.
 * Permission checks should still enforce appropriate data access restrictions,
 * for example, ensuring a patient can only view their own appointments.
 */
public enum Permissions
{
    //Reading
    CAN_READ_APPOINTMENTS,
    CAN_READ_PATIENTS,

    //Updating
    CAN_UPDATE_APPOINTMENTS,
    CAN_UPDATE_PATIENTS,
}
