package com.proyecto.sistema_hotel.servicios_hotel.dto.Request;

public class SolicitudServicioRequest {

    private Long idServicio;
    private Long idReserva;
    private String observaciones;
    private DetalleSolicitudRequest detalle;

    public Long getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Long idServicio) {
        this.idServicio = idServicio;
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

    public DetalleSolicitudRequest getDetalle() {
        return detalle;
    }

    public void setDetalle(DetalleSolicitudRequest detalle) {
        this.detalle = detalle;
    }
}
