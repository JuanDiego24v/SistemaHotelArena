package com.proyecto.sistema_hotel.servicios_hotel.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "configuracion_servicio")
public class ConfiguracionServicioEntity {
    @Id
    @Column(name = "id_servicio")
    private Long idServicio;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id_servicio")
    private ServicioEntity servicio;

    @Column(name = "minutos_minimos", nullable = false)
    private Integer minutosMinimos;

    @Column(name = "minutos_maximos", nullable = false)
    private Integer minutosMaximos;

    // GETTERS Y SETTERS

    public Long getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Long idServicio) {
        this.idServicio = idServicio;
    }

    public ServicioEntity getServicio() {
        return servicio;
    }

    public void setServicio(ServicioEntity servicio) {
        this.servicio = servicio;
    }

    public Integer getMinutosMinimos() {
        return minutosMinimos;
    }

    public void setMinutosMinimos(Integer minutosMinimos) {
        this.minutosMinimos = minutosMinimos;
    }

    public Integer getMinutosMaximos() {
        return minutosMaximos;
    }

    public void setMinutosMaximos(Integer minutosMaximos) {
        this.minutosMaximos = minutosMaximos;
    }
}