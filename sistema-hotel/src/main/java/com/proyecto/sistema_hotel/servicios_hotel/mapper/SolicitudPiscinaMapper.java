package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudPiscinaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudPiscinaResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudPiscinaEntity;

@Component
public class SolicitudPiscinaMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudPiscinaMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudPiscinaEntity toEntity(
            SolicitudPiscinaRequest request) {

        SolicitudPiscinaEntity entity = new SolicitudPiscinaEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setCantidadPersonas(
                request.getCantidadPersonas());

        return entity;
    }

    public SolicitudPiscinaResponse toResponse(
            SolicitudPiscinaEntity entity) {

        SolicitudPiscinaResponse response = new SolicitudPiscinaResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setCantidadPersonas(
                entity.getCantidadPersonas());
return response;
    }
}

