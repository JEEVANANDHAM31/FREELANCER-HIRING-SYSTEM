package com.examly.springapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class MethodNotAllowedExceptionHandler {

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
        StringBuilder supportedMethods = new StringBuilder();
        if (ex.getSupportedHttpMethods() != null) {
            for (Object method : ex.getSupportedHttpMethods()) {
                if (supportedMethods.length() > 0) {
                    supportedMethods.append(", ");
                }
                supportedMethods.append(method.toString());
            }
        } else {
            supportedMethods.append("None");
        }
                
        String message = String.format(
            "Method '%s' is not supported for this endpoint. Supported methods: %s",
            ex.getMethod(),
            supportedMethods.toString()
        );
        
        List<String> supportedMethodsList = new ArrayList<>();
        if (ex.getSupportedHttpMethods() != null) {
            for (Object method : ex.getSupportedHttpMethods()) {
                supportedMethodsList.add(method.toString());
            }
        }
        
        return ResponseEntity
            .status(HttpStatus.METHOD_NOT_ALLOWED)
            .body(Map.of(
                "error", "Method Not Allowed",
                "message", message,
                "status", 405,
                "supportedMethods", supportedMethodsList
            ));
    }
}
