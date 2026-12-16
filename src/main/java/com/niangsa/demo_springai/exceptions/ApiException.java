package com.niangsa.demo_springai.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ApiException {
    private final LocalDateTime NOW = LocalDateTime.now();


    @ExceptionHandler(HttpClientErrorException.MethodNotAllowed.class)
    public ResponseEntity<ErrorMessage> handleNotAllowedMethod(HttpClientErrorException.MethodNotAllowed e){
        HttpStatus methodNotAllowed = HttpStatus.METHOD_NOT_ALLOWED;
        ErrorMessage ex = buildErrorMessage(e, methodNotAllowed);
        return   ResponseEntity.status(methodNotAllowed).body(ex);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneric(Exception ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     *
     * @param e HttpClientErrorException
     * @param status http
     * @return ErrorMessage
     */
    private ErrorMessage buildErrorMessage(Exception e, HttpStatus status) {
        return  ErrorMessage.builder()
                .code(status.ordinal())
                .message(e.getMessage())
                .timeStamp(NOW)
                .build();
    }
}
