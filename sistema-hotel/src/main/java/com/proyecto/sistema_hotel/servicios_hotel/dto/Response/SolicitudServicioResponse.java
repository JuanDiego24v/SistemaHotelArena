package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SolicitudServicioResponse {

    private Long idSolicitud;
    private ServicioResponse servicio;
    private Long idReserva;
    private String estado;
    private LocalDateTime fechaSolicitud;
    private String observaciones;
    private BigDecimal costoTotal;
    private DetalleSolicitudResponse detalle;

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public ServicioResponse getServicio() {
        return servicio;
    }

    public void setServicio(ServicioResponse servicio) {
        this.servicio = servicio;
    }

    public Long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDateTime fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    public DetalleSolicitudResponse getDetalle() {
        return detalle;
    }

    public void setDetalle(DetalleSolicitudResponse detalle) {
        this.detalle = detalle;
    }
}