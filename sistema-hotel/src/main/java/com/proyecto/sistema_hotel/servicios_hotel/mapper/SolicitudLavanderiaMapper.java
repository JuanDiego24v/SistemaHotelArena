package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudLavanderiaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudLavanderiaResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudLavanderiaEntity;

@Component
public class SolicitudLavanderiaMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudLavanderiaMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudLavanderiaEntity toEntity(
            SolicitudLavanderiaRequest request) {

        SolicitudLavanderiaEntity entity = new SolicitudLavanderiaEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setCantidadPrendas(
                request.getCantidadPrendas());

        entity.setTipoRopa(
                request.getTipoRopa());

        return entity;
    }

    public SolicitudLavanderiaResponse toResponse(
            SolicitudLavanderiaEntity entity) {

        SolicitudLavanderiaResponse response = new SolicitudLavanderiaResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setCantidadPrendas(
                entity.getCantidadPrendas());

        response.setTipoRopa(
                entity.getTipoRopa());
return response;
    }
}

