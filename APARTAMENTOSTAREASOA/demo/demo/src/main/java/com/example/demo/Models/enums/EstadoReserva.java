package com.example.demo.Models.enums;

/**
 * Estados de una reservación en el sistema.
 */
public enum EstadoReserva {
    /** Reserva creada pero aún no confirmada */
    PENDIENTE,

    /** Reserva confirmada y activa */
    CONFIRMADA,

    /** Reserva cancelada por el cliente o sistema */
    CANCELADA,

    /** Reserva completada exitosamente */
    COMPLETADA
}
