package com.proyecto.sistema_hotel.tourvirtual.dto;

public class HotspotTourRequest {
    private String texto;

    private Double pitch;

    private Double yaw;

    private String tipo;

    private Long idEscenaOrigen;

    private Long idEscenaDestino;

    public HotspotTourRequest() {
    }

    public HotspotTourRequest(String texto, Double pitch, Double yaw, String tipo, Long idEscenaOrigen,
            Long idEscenaDestino) {
        this.texto = texto;
        this.pitch = pitch;
        this.yaw = yaw;
        this.tipo = tipo;
        this.idEscenaOrigen = idEscenaOrigen;
        this.idEscenaDestino = idEscenaDestino;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Double getPitch() {
        return pitch;
    }

    public void setPitch(Double pitch) {
        this.pitch = pitch;
    }

    public Double getYaw() {
        return yaw;
    }

    public void setYaw(Double yaw) {
        this.yaw = yaw;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Long getIdEscenaOrigen() {
        return idEscenaOrigen;
    }

    public void setIdEscenaOrigen(Long idEscenaOrigen) {
        this.idEscenaOrigen = idEscenaOrigen;
    }

    public Long getIdEscenaDestino() {
        return idEscenaDestino;
    }

    public void setIdEscenaDestino(Long idEscenaDestino) {
        this.idEscenaDestino = idEscenaDestino;
    }

}
