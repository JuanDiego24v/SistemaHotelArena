package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudAeropuertoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudAeropuertoResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudAeropuertoEntity;
import com.proyecto.sistema_hotel.servicios_hotel.enums.TipoTraslado;

@Component
public class SolicitudAeropuertoMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudAeropuertoMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudAeropuertoEntity toEntity(
            SolicitudAeropuertoRequest request) {

        SolicitudAeropuertoEntity entity = new SolicitudAeropuertoEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
        
        if (request.getTipoTraslado() != null) {
            entity.setTipoTraslado(TipoTraslado.valueOf(request.getTipoTraslado().toUpperCase()));
        }

        entity.setAeropuerto(
                request.getAeropuerto());

        entity.setCantidadPersonas(
                request.getCantidadPersonas());

        entity.setCantidadEquipaje(
                request.getCantidadEquipaje());

        return entity;
    }

    public SolicitudAeropuertoResponse toResponse(
            SolicitudAeropuertoEntity entity) {

        SolicitudAeropuertoResponse response = new SolicitudAeropuertoResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        if (entity.getTipoTraslado() != null) {
            response.setTipoTraslado(entity.getTipoTraslado().name());
        }

        response.setAeropuerto(
                entity.getAeropuerto());

        response.setCantidadPersonas(
                entity.getCantidadPersonas());

        response.setCantidadEquipaje(
                entity.getCantidadEquipaje());
return response;
    }
}
