package com.proyecto.sistema_hotel.servicios_hotel.entity;

import com.proyecto.sistema_hotel.servicios_hotel.enums.EstadoSolicitudServicio;
import com.proyecto.sistema_hotel.entity.ReservaEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitud_servicio")
public class SolicitudServicioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_solicitud")
    private Long idSolicitud;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_servicio", nullable = false)
    private ServicioEntity servicio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reserva", nullable = false)
    private ReservaEntity reserva;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoSolicitudServicio estado = EstadoSolicitudServicio.PENDIENTE;

    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDateTime fechaSolicitud;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "costo_total", precision = 10, scale = 2)
    private BigDecimal costoTotal;

    // GETTERS AND SETTERS

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public ServicioEntity getServicio() {
        return servicio;
    }

    public void setServicio(ServicioEntity servicio) {
        this.servicio = servicio;
    }

    public ReservaEntity getReserva() {
        return reserva;
    }

    public void setReserva(ReservaEntity reserva) {
        this.reserva = reserva;
    }

    public EstadoSolicitudServicio getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitudServicio estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDateTime fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    @PrePersist
    public void prePersist() {
        this.fechaSolicitud = LocalDateTime.now();
    }
}
