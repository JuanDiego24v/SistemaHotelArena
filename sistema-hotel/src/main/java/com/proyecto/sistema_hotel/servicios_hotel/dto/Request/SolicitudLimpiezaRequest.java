package com.proyecto.sistema_hotel.servicios_hotel.dto.Request;

import java.time.LocalDate;
import java.time.LocalTime;

public class SolicitudLimpiezaRequest extends DetalleSolicitudRequest {

    private LocalDate fecha;

    private LocalTime hora;

    private String tipoLimpieza;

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

    public String getTipoLimpieza() {
        return tipoLimpieza;
    }

    public void setTipoLimpieza(String tipoLimpieza) {
        this.tipoLimpieza = tipoLimpieza;
    }
}

