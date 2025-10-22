package com.mediapp.patient.appointment.model;

import java.time.LocalDateTime;

public class AppointmentResponse
{
    private String id;

    private LocalDateTime dateTime;

    private String staffName;

    private String location;

    private String title;

    private String description;

    private String status;

    private LocalDateTime dateTimeRescheduledTo;

    private String idRescheduledTo;

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public LocalDateTime getDateTime()
    {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime)
    {
        this.dateTime = dateTime;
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

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public LocalDateTime getDateTimeRescheduledTo()
    {
        return dateTimeRescheduledTo;
    }

    public void setDateTimeRescheduledTo(LocalDateTime rescheduledToDateTime)
    {
        this.dateTimeRescheduledTo = rescheduledToDateTime;
    }

    public String getIdRescheduledTo()
    {
        return idRescheduledTo;
    }

    public void setIdRescheduledTo(String idRescheduledTo)
    {
        this.idRescheduledTo = idRescheduledTo;
    }
}
