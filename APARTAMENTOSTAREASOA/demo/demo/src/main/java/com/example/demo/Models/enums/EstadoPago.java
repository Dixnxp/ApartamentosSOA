package com.example.demo.Models.enums;

/**
 * Estados posibles de un pago en el sistema.
 */
public enum EstadoPago {
    /** Pago pendiente de procesar */
    PENDIENTE,

    /** Pago procesado exitosamente */
    COMPLETADO,

    /** Pago fallido o rechazado */
    FALLIDO
}
