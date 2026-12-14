
package com.akshita.paisalekha.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.akshita.paisalekha.dto.common.ExceptionResponseDTO;
import com.akshita.paisalekha.mapper.ExceptionMapper;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handles DTO validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponseDTO> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        ExceptionResponseDTO response = ExceptionMapper.toValidationResponse(
                HttpStatus.BAD_REQUEST,
                "Validation failed",
                request.getRequestURI(),
                errors);

        return ResponseEntity.badRequest().body(response);
    }

    // Handles method-level validation errors
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionResponseDTO> handleConstraintViolation(
            ConstraintViolationException ex,
            HttpServletRequest request) {

        ExceptionResponseDTO response = ExceptionMapper.toResponse(
                HttpStatus.BAD_REQUEST,
                "Validation failed: " + ex.getMessage(),
                request);

        return ResponseEntity.badRequest().body(response);
    }

    // Handles missing resources
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDTO> handleNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        ExceptionResponseDTO response = ExceptionMapper.toResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // Handles duplicate records
    @ExceptionHandler(DuplicateResouceException.class)
    public ResponseEntity<ExceptionResponseDTO> handleDuplicate(
            DuplicateResouceException ex,
            HttpServletRequest request) {

        ExceptionResponseDTO response = ExceptionMapper.toResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    // Handles database constraint violations
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ExceptionResponseDTO> handleDataIntegrity(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        ExceptionResponseDTO response = ExceptionMapper.toResponse(
                HttpStatus.CONFLICT,
                "The requested operation violates a data constraint",
                request);

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    // Handles unexpected errors
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDTO> handleGeneralException(
            Exception ex,
            HttpServletRequest request) {

        ExceptionResponseDTO response = ExceptionMapper.toResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred",
                request);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ExceptionResponseDTO> handleInvalidRequest(
                    InvalidRequestException ex,
                    HttpServletRequest request) {

            return ResponseEntity
                            .status(HttpStatus.BAD_REQUEST)
                            .body(ExceptionMapper.toResponse(
                                            HttpStatus.BAD_REQUEST,
                                            ex.getMessage(),
                                            request));
    }
}
