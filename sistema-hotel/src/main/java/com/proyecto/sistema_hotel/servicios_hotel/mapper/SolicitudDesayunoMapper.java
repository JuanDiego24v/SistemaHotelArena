package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudDesayunoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudDesayunoResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudDesayunoEntity;

@Component
public class SolicitudDesayunoMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudDesayunoMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudDesayunoEntity toEntity(
            SolicitudDesayunoRequest request) {

        SolicitudDesayunoEntity entity = new SolicitudDesayunoEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());

        entity.setCantidadPersonas(
                request.getCantidadPersonas());

        return entity;
    }

    public SolicitudDesayunoResponse toResponse(
            SolicitudDesayunoEntity entity) {

        SolicitudDesayunoResponse response = new SolicitudDesayunoResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());

        response.setCantidadPersonas(
                entity.getCantidadPersonas());
return response;
    }
}
