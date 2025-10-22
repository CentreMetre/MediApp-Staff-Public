package com.mediapp.patient.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthWebController
{
    @GetMapping("/login")
    public String getLoginPage()
    {
        return "login"; // Return the login page view
    }


    @GetMapping("/logout")
    public String getLogoutPage(HttpServletRequest request, HttpServletResponse response) {
        // Invalidate the session to log the user out
        HttpSession session = request.getSession(false); // Get current session, do not create new
        if (session != null) {
            session.invalidate();
        }

        // Clear Spring Security context
        SecurityContextHolder.clearContext();

        // Remove JSESSIONID cookie (and any others if needed)
        jakarta.servlet.http.Cookie cookie = new jakarta.servlet.http.Cookie("JSESSIONID", null);
        cookie.setPath("/");
        cookie.setMaxAge(0); // delete immediately
        response.addCookie(cookie);

        // Optional: Clear CSRF token too, if you're using CookieCsrfTokenRepository
        jakarta.servlet.http.Cookie xsrfCookie = new jakarta.servlet.http.Cookie("XSRF-TOKEN", null);
        xsrfCookie.setPath("/");
        xsrfCookie.setMaxAge(0);
        response.addCookie(xsrfCookie);

        // Return the logout confirmation page view (e.g. templates/logout.html)
        return "logout";
    }
}
