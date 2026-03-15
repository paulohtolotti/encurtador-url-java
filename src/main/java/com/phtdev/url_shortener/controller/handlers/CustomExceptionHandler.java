package com.phtdev.url_shortener.controller.handlers;

import com.phtdev.url_shortener.dto.ErrorDTO;
import com.phtdev.url_shortener.service.exceptions.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDTO> dataIntegrityViolationException(HttpServletRequest request, DataIntegrityViolationException e) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErrorDTO dto = new ErrorDTO(Instant.now(), status.value(), "URL already registered", request.getRequestURI());
        return ResponseEntity.status(status.value()).body(dto);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorDTO> entityNotFoundException(HttpServletRequest request, EntityNotFoundException e) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ErrorDTO dto = new ErrorDTO(Instant.now(), status.value(), e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(dto);
    }
}
