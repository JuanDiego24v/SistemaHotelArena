package com.proyecto.sistema_hotel.tourvirtual.dto;

public class EscenaTourRequest {
    private String nombre;

    private String descripcion;

    private String imagen360;

    private Integer piso;

    public EscenaTourRequest() {
    }

    public EscenaTourRequest(String nombre, String descripcion, String imagen360, Integer piso) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen360 = imagen360;
        this.piso = piso;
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
}
