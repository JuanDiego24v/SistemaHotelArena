package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

import java.time.LocalDate;
import java.time.LocalTime;

public class SolicitudAeropuertoResponse extends DetalleSolicitudResponse {

    private Long idSolicitud;

    private LocalDate fecha;

    private LocalTime hora;

    private String tipoTraslado;

    private String aeropuerto;

    private Integer cantidadPersonas;

    private String cantidadEquipaje;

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

    public String getTipoTraslado() {
        return tipoTraslado;
    }

    public void setTipoTraslado(String tipoTraslado) {
        this.tipoTraslado = tipoTraslado;
    }

    public String getAeropuerto() {
        return aeropuerto;
    }

    public void setAeropuerto(String aeropuerto) {
        this.aeropuerto = aeropuerto;
    }

    public Integer getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(Integer cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    public String getCantidadEquipaje() {
        return cantidadEquipaje;
    }

    public void setCantidadEquipaje(String cantidadEquipaje) {
        this.cantidadEquipaje = cantidadEquipaje;
    }
}

