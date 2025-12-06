package com.example.demo.exceptions;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en el sistema.
 * Esta es una excepción de runtime que se usa comúnmente en operaciones de
 * lectura.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado.
     * 
     * @param message Mensaje descriptivo del error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor con mensaje y causa.
     * 
     * @param message Mensaje descriptivo del error
     * @param cause   Causa raíz de la excepción
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Método de utilidad para crear una excepción con un recurso y ID específicos.
     * 
     * @param resourceName Nombre del recurso no encontrado
     * @param fieldName    Nombre del campo usado para buscar
     * @param fieldValue   Valor del campo usado para buscar
     * @return Nueva instancia de ResourceNotFoundException
     */
    public static ResourceNotFoundException forResource(String resourceName, String fieldName, Object fieldValue) {
        String message = String.format("%s no encontrado con %s: '%s'", resourceName, fieldName, fieldValue);
        return new ResourceNotFoundException(message);
    }
}
