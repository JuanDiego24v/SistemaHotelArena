package com.proyecto.sistema_hotel.servicios_hotel.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "solicitud_evento")
public class SolicitudEventoEntity {
    @Id
    @Column(name = "id_solicitud")
    private Long idSolicitud;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id_solicitud")
    private SolicitudServicioEntity solicitudServicio;

    @Column(nullable = false, length = 150)
    private String evento;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "cantidad_personas", nullable = false)
    private Integer cantidadPersonas;

    // GETTERS Y SETTERS

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public SolicitudServicioEntity getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicioEntity solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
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