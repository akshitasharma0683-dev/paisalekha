
package com.akshita.paisalekha.mapper;

import java.time.LocalDateTime;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.akshita.paisalekha.dto.common.ExceptionResponseDTO;
@Component
public class ExceptionMapper {

    public static ExceptionResponseDTO toResponse(
            HttpStatus status,
            String message,
            HttpServletRequest request) {

        ExceptionResponseDTO response = new ExceptionResponseDTO();

        response.setTimestamp(LocalDateTime.now());
        response.setStatus(status.value());
        response.setError(status.getReasonPhrase());
        response.setMessage(message);
        response.setPath(request.getRequestURI());

        return response;
    }

    public static ExceptionResponseDTO toValidationResponse(
            HttpStatus status,
            String message,
            String path,
            Map<String, String> validationErrors) {

        ExceptionResponseDTO response = new ExceptionResponseDTO();

        response.setTimestamp(LocalDateTime.now());
        response.setStatus(status.value());
        response.setError(status.getReasonPhrase());
        response.setMessage(message);
        response.setPath(path);
        response.setValidationErrors(validationErrors);

        return response;
    }
}
