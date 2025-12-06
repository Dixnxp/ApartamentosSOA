package com.example.demo.exceptions;

/**
 * Excepción lanzada cuando se intenta realizar una operación inválida.
 * Por ejemplo, cancelar una reserva ya completada o modificar un recurso en
 * estado no permitido.
 */
public class InvalidOperationException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public InvalidOperationException(String message) {
        super(message);
    }

    /**
     * Constructor con mensaje y causa.
     * 
     * @param message Mensaje descriptivo del error
     * @param cause   Causa raíz de la excepción
     */
    public InvalidOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
