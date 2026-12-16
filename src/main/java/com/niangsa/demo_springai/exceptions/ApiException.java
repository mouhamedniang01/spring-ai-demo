package com.niangsa.demo_springai.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ApiException {

    private static final Logger log = LoggerFactory.getLogger(ApiException.class);

    /** Méthode HTTP refusée sur un de nos endpoints (ex. POST sur /ai). */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorMessage> handleNotAllowedMethod(HttpRequestMethodNotSupportedException e){
        HttpStatus methodNotAllowed = HttpStatus.METHOD_NOT_ALLOWED;
        return ResponseEntity.status(methodNotAllowed).body(buildErrorMessage(e.getMessage(), methodNotAllowed));
    }

    /** Toute autre erreur : le détail reste dans les logs, le client reçoit un message neutre. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> handleGeneric(Exception e) {
        log.error("Erreur non gérée", e);
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseEntity.status(status).body(buildErrorMessage("Une erreur interne est survenue.", status));
    }

    private ErrorMessage buildErrorMessage(String message, HttpStatus status) {
        return new ErrorMessage(message, status.value(), LocalDateTime.now());
    }
}
