package com.example.demo.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.Models.enums.EstadoPropiedad;
import com.example.demo.Models.enums.TipoPropiedad;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Entidad que representa una propiedad (apartamento) en el sistema.
 * 
 * @author ApartamentosSOA Team
 * @version 1.0
 */
@Entity
@Table(name = "propiedades")
public class PropiedadesModel {

    /** Identificador único de la propiedad */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_propiedad")
    private Long id;

    /** Propietario de la propiedad */
    @NotNull(message = "El propietario es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_propietario", referencedColumnName = "id_cliente", nullable = false)
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private UsuariosModel propietario;

    /** Tipo de propiedad (INDIVIDUAL, EMPRESA, AGENCIA) */
    @NotNull(message = "El tipo de propiedad es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoPropiedad tipo;

    /** Título descriptivo de la propiedad */
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 255, message = "El título no puede exceder 255 caracteres")
    @Column(name = "titulo", nullable = false, length = 255)
    private String titulo;

    /** Descripción detallada de la propiedad */
    @NotBlank(message = "La descripción es obligatoria")
    @Lob
    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    /** Dirección de la propiedad */
    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 255, message = "La dirección no puede exceder 255 caracteres")
    @Column(name = "direccion", nullable = false, length = 255)
    private String direccion;

    /** Ciudad donde se ubica la propiedad */
    @NotBlank(message = "La ciudad es obligatoria")
    @Size(max = 100, message = "La ciudad no puede exceder 100 caracteres")
    @Column(name = "ciudad", nullable = false, length = 100)
    private String ciudad;

    /** Código postal */
    @Size(max = 10, message = "El código postal no puede exceder 10 caracteres")
    @Column(name = "codigo_postal", length = 10)
    private String codigoPostal;

    /** País */
    @Size(max = 50, message = "El país no puede exceder 50 caracteres")
    @Column(name = "pais", length = 50)
    private String pais;

    /** Estado o provincia */
    @Size(max = 50, message = "El estado/provincia no puede exceder 50 caracteres")
    @Column(name = "estado_provincia", length = 50)
    private String estadoProvincia;

    /** Latitud para ubicación en mapa */
    @Column(name = "latitud", precision = 10, scale = 8)
    private BigDecimal latitud;

    /** Longitud para ubicación en mapa */
    @Column(name = "longitud", precision = 11, scale = 8)
    private BigDecimal longitud;

    /** Precio por noche */
    @NotNull(message = "El precio por noche es obligatorio")
    @Column(name = "precio_noche", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioNoche;

    /** Capacidad máxima de personas */
    @NotNull(message = "La capacidad de personas es obligatoria")
    @Column(name = "capacidad_personas", nullable = false, length = 3)
    private Integer capacidadPersonas;

    /** Número de habitaciones */
    @Column(name = "numero_habitaciones")
    private Integer numeroHabitaciones;

    /** Número de baños */
    @Column(name = "numero_baños")
    private Integer numeroBaños;

    /** Metros cuadrados */
    @Column(name = "metros_cuadrados")
    private Integer metrosCuadrados;

    /** Comodidades disponibles (WiFi, TV, etc.) */
    @Size(max = 255, message = "Las comodidades no pueden exceder 255 caracteres")
    @Column(name = "comodidades", length = 255)
    private String comodidades;

    /** Normas de la casa */
    @Size(max = 255, message = "Las normas no pueden exceder 255 caracteres")
    @Column(name = "normas_casa", length = 255)
    private String normasCasa;

    /** Estado de la propiedad (DISPONIBLE, NO_DISPONIBLE, MANTENIMIENTO) */
    @NotNull(message = "El estado es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoPropiedad estado;

    /** Fecha de creación del registro */
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    /** Fecha de última actualización */
    @Column(name = "fecha_actualizacion", nullable = false)
    private LocalDateTime fechaActualizacion;

    // ========== Getters y Setters ==========

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UsuariosModel getPropietario() {
        return propietario;
    }

    public void setPropietario(UsuariosModel propietario) {
        this.propietario = propietario;
    }

    public TipoPropiedad getTipo() {
        return tipo;
    }

    public void setTipo(TipoPropiedad tipo) {
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getEstadoProvincia() {
        return estadoProvincia;
    }

    public void setEstadoProvincia(String estadoProvincia) {
        this.estadoProvincia = estadoProvincia;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public BigDecimal getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(BigDecimal precioNoche) {
        this.precioNoche = precioNoche;
    }

    public Integer getCapacidadPersonas() {
        return capacidadPersonas;
    }

    public void setCapacidadPersonas(Integer capacidadPersonas) {
        this.capacidadPersonas = capacidadPersonas;
    }

    public Integer getNumeroHabitaciones() {
        return numeroHabitaciones;
    }

    public void setNumeroHabitaciones(Integer numeroHabitaciones) {
        this.numeroHabitaciones = numeroHabitaciones;
    }

    public Integer getNumeroBaños() {
        return numeroBaños;
    }

    public void setNumeroBaños(Integer numeroBaños) {
        this.numeroBaños = numeroBaños;
    }

    public Integer getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public void setMetrosCuadrados(Integer metrosCuadrados) {
        this.metrosCuadrados = metrosCuadrados;
    }

    public String getComodidades() {
        return comodidades;
    }

    public void setComodidades(String comodidades) {
        this.comodidades = comodidades;
    }

    public String getNormasCasa() {
        return normasCasa;
    }

    public void setNormasCasa(String normasCasa) {
        this.normasCasa = normasCasa;
    }

    public EstadoPropiedad getEstado() {
        return estado;
    }

    public void setEstado(EstadoPropiedad estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    // ========== Métodos del ciclo de vida ==========

    /**
     * Método ejecutado antes de persistir la entidad.
     * Inicializa las fechas de creación y actualización.
     */
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    /**
     * Método ejecutado antes de actualizar la entidad.
     * Actualiza la fecha de modificación.
     */
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    // ========== Constructores ==========

    /**
     * Constructor por defecto requerido por JPA.
     */
    public PropiedadesModel() {
    }

    /**
     * Constructor con todos los campos principales.
     * Los campos id, fechaCreacion y fechaActualizacion se generan automáticamente.
     * 
     * @param propietario        Propietario de la propiedad
     * @param tipo               Tipo de propiedad
     * @param titulo             Título
     * @param descripcion        Descripción
     * @param direccion          Dirección
     * @param ciudad             Ciudad
     * @param codigoPostal       Código postal
     * @param pais               País
     * @param estadoProvincia    Estado o provincia
     * @param latitud            Latitud
     * @param longitud           Longitud
     * @param precioNoche        Precio por noche
     * @param capacidadPersonas  Capacidad de personas
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBaños        Número de baños
     * @param metrosCuadrados    Metros cuadrados
     * @param comodidades        Comodidades
     * @param normasCasa         Normas de la casa
     * @param estado             Estado de la propiedad
     */
    public PropiedadesModel(UsuariosModel propietario, TipoPropiedad tipo, String titulo, String descripcion,
            String direccion, String ciudad, String codigoPostal, String pais, String estadoProvincia,
            BigDecimal latitud, BigDecimal longitud, BigDecimal precioNoche, Integer capacidadPersonas,
            Integer numeroHabitaciones, Integer numeroBaños, Integer metrosCuadrados, String comodidades,
            String normasCasa, EstadoPropiedad estado) {
        this.propietario = propietario;
        this.tipo = tipo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = pais;
        this.estadoProvincia = estadoProvincia;
        this.latitud = latitud;
        this.longitud = longitud;
        this.precioNoche = precioNoche;
        this.capacidadPersonas = capacidadPersonas;
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBaños = numeroBaños;
        this.metrosCuadrados = metrosCuadrados;
        this.comodidades = comodidades;
        this.normasCasa = normasCasa;
        this.estado = estado;
    }
}
