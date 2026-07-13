package com.proyecto.sistema_hotel.dto.CheckInOut;

import jakarta.validation.constraints.NotNull;

public class CheckOutRequest {

    @NotNull
    private Long idReserva;

    private String observaciones;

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
