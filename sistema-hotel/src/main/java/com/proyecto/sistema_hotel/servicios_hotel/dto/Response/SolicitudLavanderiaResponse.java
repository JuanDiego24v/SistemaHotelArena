package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

import java.time.LocalDate;
import java.time.LocalTime;

public class SolicitudLavanderiaResponse extends DetalleSolicitudResponse {

    private Long idSolicitud;

    private LocalDate fecha;

    private LocalTime hora;

    private Integer cantidadPrendas;

    private String tipoRopa;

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

    public Integer getCantidadPrendas() {
        return cantidadPrendas;
    }

    public void setCantidadPrendas(Integer cantidadPrendas) {
        this.cantidadPrendas = cantidadPrendas;
    }

    public String getTipoRopa() {
        return tipoRopa;
    }

    public void setTipoRopa(String tipoRopa) {
        this.tipoRopa = tipoRopa;
    }
}

