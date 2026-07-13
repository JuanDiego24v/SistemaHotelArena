package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudLimpiezaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudLimpiezaResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudLimpiezaEntity;

@Component
public class SolicitudLimpiezaMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudLimpiezaMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudLimpiezaEntity toEntity(
            SolicitudLimpiezaRequest request) {

        SolicitudLimpiezaEntity entity = new SolicitudLimpiezaEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setTipoLimpieza(
                request.getTipoLimpieza());

        return entity;
    }

    public SolicitudLimpiezaResponse toResponse(
            SolicitudLimpiezaEntity entity) {

        SolicitudLimpiezaResponse response = new SolicitudLimpiezaResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setTipoLimpieza(
                entity.getTipoLimpieza());
return response;
    }
}

