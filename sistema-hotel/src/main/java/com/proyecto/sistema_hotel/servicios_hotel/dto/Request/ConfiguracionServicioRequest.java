package com.proyecto.sistema_hotel.servicios_hotel.dto.Request;

public class ConfiguracionServicioRequest {
    private Integer minutosMinimos;
    private Integer minutosMaximos;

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
