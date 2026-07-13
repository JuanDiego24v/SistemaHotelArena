package com.proyecto.sistema_hotel.servicios_hotel.entity;

import com.proyecto.sistema_hotel.servicios_hotel.enums.TipoTraslado;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "solicitud_aeropuerto")
public class SolicitudAeropuertoEntity {
    @Id
    @Column(name = "id_solicitud")
    private Long idSolicitud;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id_solicitud")
    private SolicitudServicioEntity solicitudServicio;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_traslado", nullable = false)
    private TipoTraslado tipoTraslado;

    @Column(nullable = false, length = 100)
    private String aeropuerto;

    @Column(name = "cantidad_personas", nullable = false)
    private Integer cantidadPersonas;

    @Column(name = "cantidad_equipaje", length = 100)
    private String cantidadEquipaje;

    // ========================================
    // GETTERS AND SETTERS
    // ========================================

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

    public TipoTraslado getTipoTraslado() {
        return tipoTraslado;
    }

    public void setTipoTraslado(TipoTraslado tipoTraslado) {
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