package com.jhons.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en la base de datos.
 * Produce un HTTP 404 Not Found a través del GlobalExceptionHandler.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
