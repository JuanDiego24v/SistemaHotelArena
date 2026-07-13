package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudBarRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudBarResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudBarEntity;

@Component
public class SolicitudBarMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudBarMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudBarEntity toEntity(
            SolicitudBarRequest request) {

        SolicitudBarEntity entity = new SolicitudBarEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setCantidadPersonas(
                request.getCantidadPersonas());

        return entity;
    }

    public SolicitudBarResponse toResponse(
            SolicitudBarEntity entity) {

        SolicitudBarResponse response = new SolicitudBarResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setCantidadPersonas(
                entity.getCantidadPersonas());


        return response;
    }
}

