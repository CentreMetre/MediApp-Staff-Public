package com.mediapp.patient.appointment.model;

/**
 * Status of the attendance of an appointment.
 */
public enum AppointmentStatus
{
    /**
     * The appointment has been set and there is no reason to indicate the patient won't attend.
     * Should be used as the default.
     */
    SCHEDULED,
    /**
     * The appointment has been attended.
     */
    FULFILLED,
    /**
     * The appointment was cancelled.
     */
    CANCELLED,
    /**
     * The patient did not attend the appointment.
     */
    DID_NOT_ATTEND,
    /**
     * The appointment was rescheduled.
     */
    RESCHEDULED,
    /**
     * The patient has requested to reschedule the appointment.
     */
    RESCHEDULE_REQUESTED
}
