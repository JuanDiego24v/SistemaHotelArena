package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

import java.time.LocalDate;

public class SolicitudEventoResponse extends DetalleSolicitudResponse {

    private Long idSolicitud;

    private String evento;

    private LocalDate fecha;

    private Integer cantidadPersonas;

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Integer getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(Integer cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }
}

