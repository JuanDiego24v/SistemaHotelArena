package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

import java.time.LocalDate;
import java.time.LocalTime;

public class SolicitudRoomServiceResponse extends DetalleSolicitudResponse {

    private Long idSolicitud;

    private LocalDate fecha;

    private LocalTime hora;

    private String productos;

    private Integer cantidad;

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getProductos() {
        return productos;
    }

    public void setProductos(String productos) {
        this.productos = productos;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

}

