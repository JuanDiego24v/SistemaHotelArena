package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

import java.math.BigDecimal;

public class ServicioResponse {
    private Long idServicio;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Boolean disponible;
    private Boolean requiereProgramacion;
    // Categoría
    private Long idCategoria;
    private String categoria;
    // Configuración
    private Integer minutosMinimos;
    private Integer minutosMaximos;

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

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Integer getMinutosMinimos() {
        return minutosMinimos;
    }

    public void setMinutosMinimos(Integer minutosMinimos) {
        this.minutosMinimos = minutosMinimos;
    }

    public Integer getMinutosMaximos() {
        return minutosMaximos;
    }

    public void setMinutosMaximos(Integer minutosMaximos) {
        this.minutosMaximos = minutosMaximos;
    }
}
