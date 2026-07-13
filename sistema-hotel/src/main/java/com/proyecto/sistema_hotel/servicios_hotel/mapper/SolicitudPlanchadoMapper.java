package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudPlanchadoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudPlanchadoResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudPlanchadoEntity;

@Component
public class SolicitudPlanchadoMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudPlanchadoMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudPlanchadoEntity toEntity(
            SolicitudPlanchadoRequest request) {

        SolicitudPlanchadoEntity entity = new SolicitudPlanchadoEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setCantidadPrendas(
                request.getCantidadPrendas());

        return entity;
    }

    public SolicitudPlanchadoResponse toResponse(
            SolicitudPlanchadoEntity entity) {

        SolicitudPlanchadoResponse response = new SolicitudPlanchadoResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setCantidadPrendas(
                entity.getCantidadPrendas());
return response;
    }
}

