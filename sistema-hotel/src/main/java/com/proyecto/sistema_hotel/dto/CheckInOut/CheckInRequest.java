package com.proyecto.sistema_hotel.dto.CheckInOut;

import jakarta.validation.constraints.NotNull;

public class CheckInRequest {

    @NotNull
    private Long idReserva;

    private String observaciones;

    public CheckInRequest(Long idReserva, String observaciones) {
        this.idReserva = idReserva;
        this.observaciones = observaciones;
    }

    public CheckInRequest() {
    }

    public Long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}