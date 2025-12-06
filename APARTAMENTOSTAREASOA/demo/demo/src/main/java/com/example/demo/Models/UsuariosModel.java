package com.example.demo.Models;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.Models.enums.Status;
import com.example.demo.Models.enums.TipoCliente;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Entidad que representa un usuario en el sistema de apartamentos.
 * Un usuario puede ser propietario, inquilino o huésped.
 * 
 * @author ApartamentosSOA Team
 * @version 1.0
 */
@Entity
@Table(name = "usuarios")
public class UsuariosModel {

    /** Identificador único del cliente */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long id;

    /** Tipo de cliente (PROPIETARIO, INQUILINO, HUESPED) */
    @NotNull(message = "El tipo de cliente es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_cliente", nullable = false, length = 20)
    private TipoCliente tipoCliente;

    /** Nombres del cliente */
    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 35, message = "Los nombres no pueden exceder 35 caracteres")
    @Column(name = "nombres", nullable = false, length = 35)
    private String nombres;

    /** Apellido paterno del cliente */
    @NotBlank(message = "El apellido paterno es obligatorio")
    @Size(max = 35, message = "El apellido paterno no puede exceder 35 caracteres")
    @Column(name = "apellido_pat", nullable = false, length = 35)
    private String apellidoPat;

    /** Apellido materno del cliente */
    @NotBlank(message = "El apellido materno es obligatorio")
    @Size(max = 35, message = "El apellido materno no puede exceder 35 caracteres")
    @Column(name = "apellido_mat", nullable = false, length = 35)
    private String apellidoMat;

    /** Correo electrónico único del cliente */
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe ser válido")
    @Size(max = 50, message = "El email no puede exceder 50 caracteres")
    @Column(name = "email", unique = true, nullable = false, length = 50)
    private String email;

    /** Número de teléfono del cliente */
    @Size(max = 15, message = "El teléfono no puede exceder 15 caracteres")
    @Column(name = "telefono", length = 15)
    private String telefono;

    /** Fecha de nacimiento del cliente */
    @Column(name = "fecha_nacimiento")
    private Date fechaNacimiento;

    /** Número de identificación oficial (INE) */
    @Size(max = 20, message = "El número de INE no puede exceder 20 caracteres")
    @Column(name = "numero_ine", unique = true, length = 20)
    private String ine;

    /** Dirección del cliente */
    @Size(max = 100, message = "La dirección no puede exceder 100 caracteres")
    @Column(name = "direccion", length = 100)
    private String direccion;

    /** Fecha de registro del cliente en el sistema */
    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    /** Estado de la cuenta (ACTIVO, INACTIVO, SUSPENDIDO) */
    @NotNull(message = "El estatus es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "estatus", nullable = false)
    private Status estatus;

    /** Contraseña encriptada del cliente */
    @NotBlank(message = "La contraseña es obligatoria")
    @Column(name = "password", nullable = false, length = 64)
    private String password;

    /** Fecha y hora del último acceso del cliente */
    @Column(name = "ultimo_acceso", nullable = false)
    private LocalDateTime ultimoAcceso;

    /** Relación con mensajes enviados por el usuario */
    @OneToMany(mappedBy = "remitente", cascade = CascadeType.ALL)
    private List<MensajesModel> mensajesEnviados;

    /** Relación con mensajes recibidos por el usuario */
    @OneToMany(mappedBy = "destinatario", cascade = CascadeType.ALL)
    private List<MensajesModel> mensajesRecibidos;

    // ========== Getters y Setters ==========

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPat() {
        return apellidoPat;
    }

    public void setApellidoPat(String apellidoPat) {
        this.apellidoPat = apellidoPat;
    }

    public String getApellidoMat() {
        return apellidoMat;
    }

    public void setApellidoMat(String apellidoMat) {
        this.apellidoMat = apellidoMat;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getIne() {
        return ine;
    }

    public void setIne(String ine) {
        this.ine = ine;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Status getEstatus() {
        return estatus;
    }

    public void setEstatus(Status estatus) {
        this.estatus = estatus;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(LocalDateTime ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    // ========== Métodos del ciclo de vida ==========

    /**
     * Método ejecutado antes de persistir la entidad.
     * Inicializa las fechas de registro y último acceso.
     */
    @PrePersist
    protected void onCreate() {
        fechaRegistro = LocalDateTime.now();
        ultimoAcceso = LocalDateTime.now();
    }

    // ========== Constructores ==========

    /**
     * Constructor por defecto requerido por JPA.
     */
    public UsuariosModel() {
    }

    /**
     * Constructor con todos los campos principales.
     * Los campos id, fechaRegistro y ultimoAcceso se generan automáticamente.
     * 
     * @param tipoCliente     Tipo de cliente
     * @param nombres         Nombres del cliente
     * @param apellidoPat     Apellido paterno
     * @param apellidoMat     Apellido materno
     * @param email           Correo electrónico
     * @param telefono        Teléfono de contacto
     * @param fechaNacimiento Fecha de nacimiento
     * @param ine             Número de INE
     * @param direccion       Dirección
     * @param estatus         Estado de la cuenta
     * @param password        Contraseña
     */
    public UsuariosModel(TipoCliente tipoCliente, String nombres, String apellidoPat, String apellidoMat,
            String email, String telefono, Date fechaNacimiento, String ine, String direccion, Status estatus,
            String password) {
        this.tipoCliente = tipoCliente;
        this.nombres = nombres;
        this.apellidoPat = apellidoPat;
        this.apellidoMat = apellidoMat;
        this.email = email;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.ine = ine;
        this.direccion = direccion;
        this.estatus = estatus;
        this.password = password;
    }
}
