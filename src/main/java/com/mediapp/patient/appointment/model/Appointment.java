package com.mediapp.patient.appointment.model;

import com.mediapp.patient.model.Patient;
import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointments",
        uniqueConstraints =
            {@UniqueConstraint(columnNames =
                {"patient_nhs_number",
                    "date_time"}
            )
            } //Unique constraint ensures that there is only one appointment per patient at a given time
    )
public class Appointment
{
    /**
     * Unique id for the appointment
     */
    @Id
    @UuidGenerator
    private UUID id;

    /**
     * The NHS number of the patient who this appointment belongs to
     */
    @ManyToOne
    @JoinColumn(name = "patient_nhs_number")
    private Patient patient;

    /**
     * The date and time of the appointment
     */
    private LocalDateTime dateTime;

    /**
     * The ID of the doctor who this appointment is with.
     */
    private String staffId;

    /**
     * The name of the staff member/doctor who this appointment is with
     */
    private String staffName;

    /**
     * The location of the appointment.
     * Recommended to consist of surgery/hospital name, address, and postcode, but can have more data if needed.
     */
    private String location;

    /**
     * The title of the appointment, couple word summary of the reason for the appointment
     */
    private String title;

    /**
     * The description of the appointment, a concise detailed explanation of the reason for the appointment
     */
    private String description;

    /**
     * Used to mark the status of an appointment.
     * @see AppointmentStatus
     */
    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    /**
     * Used if this appointment is rescheduled to another appointment.
     * This variable will equal the appointment/the ID of the appointment it was rescheduled to.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rescheduled_to_id")
    private Appointment rescheduledTo;

    public UUID getId()
    {
        return id;
    }

    public void setId(UUID id)
    {
        this.id = id;
    }

    public Patient getPatient()
    {
        return patient;
    }

    public void setPatient(Patient patient)
    {
        this.patient = patient;
    }

    public LocalDateTime getDateTime()
    {
        return dateTime;
    }

    public void setDateTime(LocalDateTime appointmentDateTime)
    {
        this.dateTime = appointmentDateTime;
    }

    public String getStaffId()
    {
        return staffId;
    }

    public void setStaffId(String staffId)
    {
        this.staffId = staffId;
    }

    public String getStaffName()
    {
        return staffName;
    }

    public void setStaffName(String staffName)
    {
        this.staffName = staffName;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public AppointmentStatus getStatus()
    {
        return status;
    }

    public void setStatus(AppointmentStatus status)
    {
        this.status = status;
    }

    public Appointment getRescheduledTo()
    {
        return rescheduledTo;
    }

    public void setRescheduledTo(Appointment rescheduledToID)
    {
        this.rescheduledTo = rescheduledToID;
    }
}
