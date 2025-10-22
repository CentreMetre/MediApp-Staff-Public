package com.mediapp.patient.config;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler
{
    Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Object> handleEntityNotFoundException(EntityNotFoundException e)
    {
        logger.info("Entity not found: {}", e.getMessage());
//        return ResponseEntity.status(404).body(e.getMessage());

        return new ResponseEntity<>(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 404,
                "error", "Entity not found",
                "message", e.getMessage()),
                HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Object> handleResponseStatusException(ResponseStatusException e)
    {
        logger.warn("Bad Request: {}", e.getMessage());
        return new ResponseEntity<>(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 400,
                "error", "Bad Request",
                "message", e.getMessage()),
                HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Object> handleAccessDeniedException(AccessDeniedException e)
    {
        return new ResponseEntity<>(Map.of(
                "timestamp", LocalDateTime.now(),
                "status", 403,
                "error", "Forbidden",
                "message", e.getMessage()),
                HttpStatus.FORBIDDEN);
    }
}
