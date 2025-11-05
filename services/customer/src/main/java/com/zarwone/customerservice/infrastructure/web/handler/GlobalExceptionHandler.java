package com.zarwone.customerservice.infrastructure.web.handler;

import com.zarwone.customerservice.infrastructure.web.dto.ErrorResponse;
import com.zarwone.customerservice.shared.exception.CustomerException;
import com.zarwone.customerservice.shared.exception.CustomerNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.jpa.JpaSystemException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.http.HttpStatus.*;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static String getMessage(CustomerException exception) {
        log.error(exception.getLocalizedMessage(), exception);
        return exception.getLocalizedMessage();
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<String> handleGenericException(CustomerNotFoundException exception) {
        return ResponseEntity
                .status(NOT_FOUND)
                .body(getMessage(exception));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException exp) {
        log.error("Invalid Method Argument: {}", exp.getLocalizedMessage(), exp);
        Map<String, String> errors = new HashMap<>();
        exp.getBindingResult().getAllErrors()
                .forEach(error -> {
                    var fieldName = ((FieldError) error).getField();
                    var errorMessage = error.getDefaultMessage();
                    errors.put(fieldName, errorMessage);
                });

        return ResponseEntity
                .status(BAD_REQUEST)
                .body(new ErrorResponse(errors));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolation(DataIntegrityViolationException exception) {
        log.error("Data integrity violation: {}", exception.getMessage(), exception);

        // Vérifier si c’est une violation de contrainte unique sur l’email
        if (exception.getCause() instanceof org.hibernate.exception.ConstraintViolationException cve) {
            String constraintName = cve.getConstraintName();

            if ("customer_email_key".equalsIgnoreCase(constraintName)) {
                return ResponseEntity
                        .status(CONFLICT)
                        .body("Email already exists");
            }
        }

        return ResponseEntity
                .status(CONFLICT)
                .body("Data integrity violation");
    }

    @ExceptionHandler(JpaSystemException.class)
    public ResponseEntity<String> handleJpaSystemException(JpaSystemException ex) {
        log.error("JPA system exception: {}", ex.getMessage(), ex);

        Throwable cause = ex.getMostSpecificCause();

        // Vérifier si c'est une modification d'un NaturalId immuable
        if (cause instanceof org.hibernate.HibernateException &&
                cause.getMessage() != null &&
                cause.getMessage().contains("immutable natural identifier")) {

            return ResponseEntity
                    .status(BAD_REQUEST)
                    .body("Modification of immutable field is not allowed (email or other natural ID).");
        }

        // Pour les autres JpaSystemException, renvoyer un message générique
        return ResponseEntity
                .status(INTERNAL_SERVER_ERROR)
                .body("A database system error occurred. Please contact support.");
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<String> handleNoHandlerFoundException(NoHandlerFoundException exception) {
        log.warn("No handler found for request: {} {}", exception.getHttpMethod(), exception.getRequestURL());
        return ResponseEntity
                .status(NOT_FOUND)
                .body(String.format("Endpoint %s %s not found", exception.getHttpMethod(), exception.getRequestURL()));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<String> handleMethodNotSupported(HttpRequestMethodNotSupportedException exception) {
        log.warn("HTTP method not supported: {}", exception.getMessage());
        return ResponseEntity
                .status(METHOD_NOT_ALLOWED)
                .body(String.format("Method %s not supported for this endpoint", exception.getMethod()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception exception) {
        log.error(exception.getLocalizedMessage(), exception);
        return ResponseEntity
                .status(INTERNAL_SERVER_ERROR)
                .body("An unexpected error occurred. Please try again later");
    }
}
