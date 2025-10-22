package com.mediapp.patient.appointment.web;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.UUID;

@Controller
public class AppointmentWebController
{
    Logger logger = LoggerFactory.getLogger(AppointmentWebController.class);

    @GetMapping("/appointments")
    public String appointmentPage(Principal principal, Model model, HttpServletRequest request)
    {
        System.out.println("Session ID (GET): " + request.getSession().getId());
        return "appointment";
    }

    @PostMapping("/post-proxy/appointments/cancel")
    public String handleCancellationConfirmationPage(@RequestParam String appointmentId, @RequestParam(required = false) String backUrl, RedirectAttributes redirectAttrs)
    {
        try {
            UUID.fromString(appointmentId);
        }
        catch (IllegalArgumentException e)
        {
            appointmentId = "error";
        }

        backUrl = (backUrl != null) ? backUrl : "/appointments";

        redirectAttrs.addFlashAttribute("appointmentId", appointmentId);
        redirectAttrs.addFlashAttribute("backUrl", backUrl);

        logger.info("POST /appointments/cancel - appointmentId: {} & backUrl: {}", appointmentId, backUrl);
        return "redirect:/appointments/cancel";
    }

    @GetMapping("/appointments/cancel")
    public String cancelAppointmentPage(@ModelAttribute(value = "appointmentId", binding = false) String appointmentId,
                                        @ModelAttribute(value = "backUrl", binding = false) String backUrl,
                                        Model model)
    {
        model.addAttribute("appointmentId", appointmentId);
        model.addAttribute("backUrl", backUrl != null ? backUrl : "/appointments");
        model.addAttribute("action", "cancel");

        logger.info("GET /appointments/cancel model - appointmentId: {} & backUrl: {}", appointmentId, backUrl);
        return "appointment-confirmation-prompt";
    }

    @PostMapping("/post-proxy/appointments/reschedule")
    public String requestReschedulePage(@RequestParam String appointmentId, @RequestParam(required = false) String backUrl, RedirectAttributes redirectAttrs)
    {
        redirectAttrs.addFlashAttribute("appointmentId", appointmentId);
        redirectAttrs.addFlashAttribute("backUrl", backUrl);

        return "redirect:/appointments/reschedule";
    }

    @GetMapping("/appointments/reschedule")
    public String rescheduleAppointmentPage(@ModelAttribute(value = "appointmentId", binding = false) String appointmentId,
                                            @ModelAttribute(value = "backUrl", binding = false) String backUrl,
                                            Model model)
    {
        appointmentId = (String) model.getAttribute("appointmentId");
        backUrl = (String) model.getAttribute("backUrl");

        model.addAttribute("appointmentId", appointmentId);
        model.addAttribute("backUrl", backUrl != null ? backUrl : "/appointments");
        model.addAttribute("action", "reschedule");

        logger.info("GET /appointments/reschedule model - appointmentId: {} & backUrl: {}", appointmentId, backUrl);
        return "appointment-confirmation-prompt";
    }

    @PostMapping("/post-proxy/appointment/confirmed")
    public String confirmedPagePost(@RequestParam String appointmentId, @RequestParam String action, RedirectAttributes redirectAttrs)
    {
        redirectAttrs.addFlashAttribute("appointmentId", appointmentId);
        if (action.equals("reschedule")) {
            redirectAttrs.addFlashAttribute("actionCompletedString", "Appointment Rescheduled");
            redirectAttrs.addFlashAttribute("whatNextString", "Your appointment has been marked for rescheduling. You will be contacted to arrange a new time.");
        }
        if (action.equals("cancel")) {
            redirectAttrs.addFlashAttribute("actionCompletedString", "Appointment Cancelled");
            redirectAttrs.addFlashAttribute("whatNextString", "Your appointment has been cancelled. No further action is required. If you wish to book a new appointment, contact your GP.");
        }
        logger.info("POST /appointment/confirmed - appointmentId: {}, action: {}", appointmentId, action);
        return "redirect:/appointments/confirmed";
    }

    @GetMapping("/appointments/confirmed")
    public String confirmedPageGet(@ModelAttribute(value = "appointmentId", binding = false) String appointmentId,
                                            @ModelAttribute(value = "actionCompletedString", binding = false) String actionCompletedString,
                                            @ModelAttribute(value = "whatNextString", binding = false) String whatNextString,
                                            Model model)
    {
        model.addAttribute("appointmentId", appointmentId);
        model.addAttribute("actionCompletedString", actionCompletedString);
        model.addAttribute("whatNextString", whatNextString);


        return "data-change-confirmation";
    }

//    @GetMapping("/appointments/confirmed")
//    public String confirmedPageGet(@)
}