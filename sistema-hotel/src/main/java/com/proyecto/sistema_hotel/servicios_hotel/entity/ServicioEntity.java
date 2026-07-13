package com.proyecto.sistema_hotel.servicios_hotel.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "servicio")
public class ServicioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicio")
    private Long idServicio;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(name = "requiere_programacion", nullable = false)
    private Boolean requiereProgramacion = false;

    // RELACIONES
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria", nullable = false)
    private CategoriaServicioEntity categoria;

    @OneToMany(mappedBy = "servicio", fetch = FetchType.LAZY)
    private List<SolicitudServicioEntity> solicitudes;

    @OneToOne(mappedBy = "servicio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private ConfiguracionServicioEntity configuracion;

    // GETTERS Y SETTERS

    public Long getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Long idServicio) {
        this.idServicio = idServicio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Boolean getRequiereProgramacion() {
        return requiereProgramacion;
    }

    public void setRequiereProgramacion(Boolean requiereProgramacion) {
        this.requiereProgramacion = requiereProgramacion;
    }

    public CategoriaServicioEntity getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaServicioEntity categoria) {
        this.categoria = categoria;
    }

    public List<SolicitudServicioEntity> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List<SolicitudServicioEntity> solicitudes) {
        this.solicitudes = solicitudes;
    }

    public ConfiguracionServicioEntity getConfiguracion() {
        return configuracion;
    }

    public void setConfiguracion(ConfiguracionServicioEntity configuracion) {
        this.configuracion = configuracion;
    }
}
