package com.proyecto.sistema_hotel.servicios_hotel.dto.Response;

public class ConfiguracionServicioResponse {
    private Long idServicio;
    private Integer minutosMinimos;
    private Integer minutosMaximos;

    public Long getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Long idServicio) {
        this.idServicio = idServicio;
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
