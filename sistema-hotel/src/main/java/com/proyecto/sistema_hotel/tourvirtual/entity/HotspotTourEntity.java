package com.proyecto.sistema_hotel.tourvirtual.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hotspot_tour")
public class HotspotTourEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_hotspot")
    private Long idHotspot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_escena", nullable = false)
    private EscenaTourEntity escena;

    @Column(length = 200)
    private String texto;

    @Column
    private Double pitch;

    @Column
    private Double yaw;

    @Column(length = 30)
    private String tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "escena_destino")
    private EscenaTourEntity escenaDestino;

    public HotspotTourEntity() {
    }

    public Long getIdHotspot() {
        return idHotspot;
    }

    public void setIdHotspot(Long idHotspot) {
        this.idHotspot = idHotspot;
    }

    public EscenaTourEntity getEscena() {
        return escena;
    }

    public void setEscena(EscenaTourEntity escena) {
        this.escena = escena;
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

    public EscenaTourEntity getEscenaDestino() {
        return escenaDestino;
    }

    public void setEscenaDestino(EscenaTourEntity escenaDestino) {
        this.escenaDestino = escenaDestino;
    }
}