package com.proyecto.sistema_hotel.tourvirtual.dto;

import java.util.List;

public class EscenaTourResponse {
    private Long idEscena;

    private String nombre;

    private String descripcion;

    private String imagen360;

    private Integer piso;

    private Boolean activa;

    private List<HotspotTourResponse> hotspots;

    public EscenaTourResponse() {
    }

    public EscenaTourResponse(Long idEscena, String nombre, String descripcion, String imagen360, Integer piso,
            Boolean activa, List<HotspotTourResponse> hotspots) {
        this.idEscena = idEscena;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen360 = imagen360;
        this.piso = piso;
        this.activa = activa;
        this.hotspots = hotspots;
    }

    public Long getIdEscena() {
        return idEscena;
    }

    public void setIdEscena(Long idEscena) {
        this.idEscena = idEscena;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getImagen360() {
        return imagen360;
    }

    public void setImagen360(String imagen360) {
        this.imagen360 = imagen360;
    }

    public Integer getPiso() {
        return piso;
    }

    public void setPiso(Integer piso) {
        this.piso = piso;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public List<HotspotTourResponse> getHotspots() {
        return hotspots;
    }

    public void setHotspots(List<HotspotTourResponse> hotspots) {
        this.hotspots = hotspots;
    }

}
