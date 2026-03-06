package com.example.practicaexpo.exception;

import org.springframework.http.HttpStatus;

/**
 * Excepción de negocio personalizada
 */
public class BusinessException extends RuntimeException {
    private final HttpStatus status;
    private final String error;

    public BusinessException(String message, HttpStatus status, String error) {
        super(message);
        this.status = status;
        this.error = error;
    }

    public BusinessException(String message, HttpStatus status) {
        super(message);
        this.status = status;
        this.error = "Error de negocio";
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }
}

