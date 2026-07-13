package com.proyecto.sistema_hotel.servicios_hotel.dto.Request;

import java.time.LocalDate;
import java.time.LocalTime;

public class SolicitudGimnasioRequest extends DetalleSolicitudRequest {

    private LocalDate fecha;

    private LocalTime hora;

    private Integer cantidadPersonas;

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

    public Integer getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(Integer cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }
}

