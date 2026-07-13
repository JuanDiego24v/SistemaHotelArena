package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudGimnasioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudGimnasioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudGimnasioEntity;

@Component
public class SolicitudGimnasioMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudGimnasioMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudGimnasioEntity toEntity(
            SolicitudGimnasioRequest request) {

        SolicitudGimnasioEntity entity = new SolicitudGimnasioEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setCantidadPersonas(
                request.getCantidadPersonas());

        return entity;
    }

    public SolicitudGimnasioResponse toResponse(
            SolicitudGimnasioEntity entity) {

        SolicitudGimnasioResponse response = new SolicitudGimnasioResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setCantidadPersonas(
                entity.getCantidadPersonas());
return response;
    }
}

