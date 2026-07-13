package com.proyecto.sistema_hotel.tourvirtual.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "escena_tour")
public class EscenaTourEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_escena")
    private Long idEscena;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", length = 300)
    private String descripcion;

    @Column(name = "imagen_360", nullable = false, length = 500)
    private String imagen360;

    @Column(name = "piso", nullable = false)
    private Integer piso;

    @Column(name = "activa")
    private Boolean activa = true;

    @OneToMany(mappedBy = "escena", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<HotspotTourEntity> hotspots = new ArrayList<>();

    // Constructor vacío
    public EscenaTourEntity() {
    }

    // Constructor con parámetros
    public EscenaTourEntity(String nombre, String descripcion, String imagen360, Integer piso, Boolean activa) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen360 = imagen360;
        this.piso = piso;
        this.activa = activa;
    }

    // Getters y Setters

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

    public List<HotspotTourEntity> getHotspots() {
        return hotspots;
    }

    public void setHotspots(List<HotspotTourEntity> hotspots) {
        this.hotspots = hotspots;
    }
}
