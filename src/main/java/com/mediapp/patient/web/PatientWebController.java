package com.mediapp.patient.web;

import com.mediapp.patient.security.PatientUserDetails;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.ServletWebRequest;

import java.util.Enumeration;
import java.util.Map;

@Controller
public class PatientWebController implements ErrorController
{
    Logger logger = LoggerFactory.getLogger(PatientWebController.class);

    private final ErrorAttributes errorAttributes;

    public PatientWebController(ErrorAttributes errorAttributes)
    {
        this.errorAttributes = errorAttributes;
    }


    @GetMapping("/")
    public String homePage(Model model)
    {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        PatientUserDetails userDetails = (PatientUserDetails) auth.getPrincipal();
        String firstName = userDetails.getFirstName();
        model.addAttribute("firstName", firstName);
        return "index";
    }

    @GetMapping("/account")
    public String accountPage()
    {
        return "account"; // Return the account page view
    }

    @GetMapping("/patient/update")
    public String updatePatientPage()
    {
        return "update-patient"; // Return the update patient page view
    }

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpServletResponse response, Model model)
    {
        ServletWebRequest webRequest = new ServletWebRequest(request);

        Map<String, Object> errorAttributesMap = errorAttributes.getErrorAttributes(webRequest,
                ErrorAttributeOptions.defaults());

        Integer statusCode = (Integer) errorAttributesMap.getOrDefault("status", 500);
        String errorMessage;//= (String) errorAttributesMap.getOrDefault("error", "Could not retrieve error message (backend)");
        String requestUri = (String) errorAttributesMap.get("path");

        Throwable throwable = errorAttributes.getError(webRequest);

        if (throwable != null && throwable.getMessage() != null)
        {
            errorMessage = throwable.getMessage();
            logger.error(throwable.getMessage(), throwable);
        }
        else
        {
            errorMessage = "An unexpected error occurred. Please try again later.";
        }

        if (statusCode == null)
        {
            statusCode = 500;
        }

        if (requestUri == null)
        {
            requestUri = "(Could not retrieve location)";
        }
        switch (statusCode)
        {
            case 404:
                errorMessage = "Sorry, the page at '" + requestUri + "' was not found. If you got here via a link on this site, please contact support.";
                break;
            case 403:
                errorMessage = "Access denied to '" + requestUri + "'. You do not have permission to access this page.";
                break;
            case 500:
                errorMessage = "Internal Server Error. Please try again later or contact support.";
                break;
            default:
                String servletRequestError = (String) request.getAttribute("javax.servlet.error.message");
                if (servletRequestError != null && !servletRequestError.trim().isEmpty())
                {
                    errorMessage = servletRequestError.trim();
                    break;
                }
                errorMessage = "Internal Server Error. Could not retrieve reason. Please try again later or contact support.";
                break;
        }

        response.setStatus(statusCode);
        model.addAttribute("errorMessage", errorMessage);
        model.addAttribute("statusCode", statusCode);

        return "error";
    }


}
