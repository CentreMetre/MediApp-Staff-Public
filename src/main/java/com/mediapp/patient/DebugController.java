package com.mediapp.patient;

import com.mediapp.patient.security.PatientUserDetails;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DebugController
{
    @GetMapping("/debug/auth")
    public String debugAuth(Authentication authentication)
    {
        Object principal = authentication.getPrincipal();

        StringBuilder sb = new StringBuilder();
        sb.append("Principal class: ").append(principal.getClass().getName()).append("\n");

        if (principal instanceof PatientUserDetails pud) {
            sb.append("NHS Number: ").append(pud.getNhsNumber()).append("\n");
            sb.append("Authorities: ").append(pud.getAuthorities()).append("\n");
            sb.append("Permissions: ").append(pud.getPermissions()).append("\n");
        } else {
            sb.append("Principal is not of type PatientUserDetails.");
        }

        return sb.toString();
    }


    @GetMapping("/session-timeout")
    public String getSessionTimeout(HttpSession session) {
        int timeout = session.getMaxInactiveInterval();
        return "Session timeout (seconds): " + timeout;
    }

    @GetMapping("/getbodytest")
    public String getBodyTest(@RequestParam String variable)
    {
        return "Variable";
    }

    @GetMapping("/csrf")
    @ResponseBody
    public CsrfToken csrf(CsrfToken token) {
        return token;  // returns token value Spring generated (including token.getToken())
    }
}
