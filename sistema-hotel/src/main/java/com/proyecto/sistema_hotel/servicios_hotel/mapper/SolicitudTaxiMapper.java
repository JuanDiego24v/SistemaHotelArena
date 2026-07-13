package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudTaxiRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudTaxiResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudTaxiEntity;

@Component
public class SolicitudTaxiMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudTaxiMapper(SolicitudServicioMapper solicitudServicioMapper) {
        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudTaxiEntity toEntity(SolicitudTaxiRequest request) {

        SolicitudTaxiEntity entity = new SolicitudTaxiEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
        entity.setDestino(request.getDestino());
        entity.setCantidadPersonas(request.getCantidadPersonas());

        return entity;
    }

    public SolicitudTaxiResponse toResponse(SolicitudTaxiEntity entity) {

        SolicitudTaxiResponse response = new SolicitudTaxiResponse();

        response.setIdSolicitud(entity.getIdSolicitud());
        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());
        response.setDestino(entity.getDestino());
        response.setCantidadPersonas(entity.getCantidadPersonas());
return response;
    }
}

