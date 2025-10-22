package com.mediapp.patient.appointment;

import com.mediapp.patient.appointment.model.Appointment;
import com.mediapp.patient.appointment.model.AppointmentResponse;
import com.mediapp.patient.appointment.model.AppointmentStatus;

public class Util
{

    public static AppointmentResponse toAppointmentResponse(Appointment appointment)
    {
        AppointmentResponse response = new AppointmentResponse();
        response.setId(appointment.getId().toString());
        response.setDateTime(appointment.getDateTime());
        response.setStaffName(appointment.getStaffName());
        response.setLocation(appointment.getLocation());
        response.setTitle(appointment.getTitle());
        response.setDescription(appointment.getDescription());
        response.setStatus(appointment.getStatus().toString());
        return response;
    }

    public static AppointmentResponse toAppointmentResponse(Appointment appointment, Appointment rescheduledTo)
    {
        AppointmentResponse response = toAppointmentResponse(appointment);
        if (rescheduledTo != null)
        {
            response.setIdRescheduledTo(rescheduledTo.getId().toString());
            response.setDateTimeRescheduledTo(rescheduledTo.getDateTime());
        }
        return response;
    }
}
