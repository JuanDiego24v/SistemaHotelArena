package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudRestauranteRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudRestauranteResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudRestauranteEntity;

@Component
public class SolicitudRestauranteMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudRestauranteMapper(SolicitudServicioMapper solicitudServicioMapper) {
        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudRestauranteEntity toEntity(SolicitudRestauranteRequest request) {

        SolicitudRestauranteEntity entity = new SolicitudRestauranteEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
        entity.setCantidadPersonas(request.getCantidadPersonas());

        return entity;
    }

    public SolicitudRestauranteResponse toResponse(SolicitudRestauranteEntity entity) {

        SolicitudRestauranteResponse response = new SolicitudRestauranteResponse();

        response.setIdSolicitud(entity.getIdSolicitud());
        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());
        response.setCantidadPersonas(entity.getCantidadPersonas());
return response;
    }
}

