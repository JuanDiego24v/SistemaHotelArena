package com.proyecto.sistema_hotel.tourvirtual.dto;

public class HotspotTourResponse {
    private Long idHotspot;

    private String texto;

    private Double pitch;

    private Double yaw;

    private String tipo;

    private Long idEscenaDestino;

    private String nombreEscenaDestino;

    public HotspotTourResponse() {
    }

    public HotspotTourResponse(Long idHotspot, String texto, Double pitch, Double yaw, String tipo,
            Long idEscenaDestino, String nombreEscenaDestino) {
        this.idHotspot = idHotspot;
        this.texto = texto;
        this.pitch = pitch;
        this.yaw = yaw;
        this.tipo = tipo;
        this.idEscenaDestino = idEscenaDestino;
        this.nombreEscenaDestino = nombreEscenaDestino;
    }

    public Long getIdHotspot() {
        return idHotspot;
    }

    public void setIdHotspot(Long idHotspot) {
        this.idHotspot = idHotspot;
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

    public Long getIdEscenaDestino() {
        return idEscenaDestino;
    }

    public void setIdEscenaDestino(Long idEscenaDestino) {
        this.idEscenaDestino = idEscenaDestino;
    }

    public String getNombreEscenaDestino() {
        return nombreEscenaDestino;
    }

    public void setNombreEscenaDestino(String nombreEscenaDestino) {
        this.nombreEscenaDestino = nombreEscenaDestino;
    }

}
