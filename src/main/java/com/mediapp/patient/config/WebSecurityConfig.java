package com.mediapp.patient.config;

import com.mediapp.patient.security.PatientUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

import com.mediapp.patient.repository.PatientRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig
{
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        CsrfTokenRequestAttributeHandler requestHandler = new CsrfTokenRequestAttributeHandler();
        //Override the handler to not use XorCsrfTokenRequestAttributeHandler, and use the legacy behaviour:
        requestHandler.setCsrfRequestAttributeName(null); // Use default "_csrf" //fixes CSRF token error causing 403 on authenticated POSTs (non login POSTs)
        http
            .exceptionHandling(
                exception -> exception
                    .authenticationEntryPoint((request, response, authException) -> {
                        String uri = request.getRequestURI();
                        if (request.getRequestedSessionId() != null && !request.isRequestedSessionIdValid()) {
                            response.sendRedirect("/logout?reason=inactivity");
                            return;
                        }

                        // Redirect unauthenticated requests to login with error param
                        response.sendRedirect("/login?error=noAuthentication");
                    })
                )
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/login", "/login**",
                        "/logout",
                        "/error", "/error",
                        "/css/**", "/js/**", "/assets/**").permitAll()
                    .anyRequest().authenticated())
                .formLogin(form -> form
                    .loginPage("/login")
                    .loginProcessingUrl("/auth/login")
                    .failureUrl("/login?error=badCredentials")
                    .defaultSuccessUrl("/", true)
                    .permitAll())
                .logout(logout -> logout
                    .logoutUrl("/logout")
                    .invalidateHttpSession(true)
                    .deleteCookies("JSESSIONID")
                    .logoutSuccessUrl("/logout?reason=logout"))
                .csrf(csrf -> csrf
                    .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                    .csrfTokenRequestHandler(requestHandler))
                .sessionManagement(session -> session
                        .invalidSessionUrl("/logout?reason=inactivity")
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                        .maximumSessions(1)
                        .maxSessionsPreventsLogin(true)
                        .expiredUrl("/logout?reason=expired")
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }
}
