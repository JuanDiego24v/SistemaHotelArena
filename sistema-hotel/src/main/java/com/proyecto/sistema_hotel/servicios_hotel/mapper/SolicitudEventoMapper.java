package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudEventoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudEventoResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudEventoEntity;

@Component
public class SolicitudEventoMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudEventoMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudEventoEntity toEntity(
            SolicitudEventoRequest request) {

        SolicitudEventoEntity entity = new SolicitudEventoEntity();

        entity.setEvento(request.getEvento());
        entity.setFecha(request.getFecha());

        entity.setCantidadPersonas(
                request.getCantidadPersonas());

        return entity;
    }

    public SolicitudEventoResponse toResponse(
            SolicitudEventoEntity entity) {

        SolicitudEventoResponse response = new SolicitudEventoResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setEvento(
                entity.getEvento());

        response.setFecha(
                entity.getFecha());

        response.setCantidadPersonas(
                entity.getCantidadPersonas());
return response;
    }
}

