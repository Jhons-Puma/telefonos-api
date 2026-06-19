package com.jhons.exception;

/**
 * Excepción lanzada cuando se intenta crear un recurso que ya existe
 * (por ejemplo, una marca con nombre duplicado).
 * Produce un HTTP 409 Conflict a través del GlobalExceptionHandler.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
