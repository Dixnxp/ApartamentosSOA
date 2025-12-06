package com.example.demo.Models.enums;

/**
 * Tipos de cliente en el sistema de apartamentos.
 * Define el rol del usuario en la plataforma.
 */
public enum TipoCliente {
    /** Cliente que posee propiedades para rentar */
    PROPIETARIO,

    /** Cliente que renta propiedades a largo plazo */
    INQUILINO,

    /** Cliente que renta propiedades a corto plazo */
    HUESPED
}
