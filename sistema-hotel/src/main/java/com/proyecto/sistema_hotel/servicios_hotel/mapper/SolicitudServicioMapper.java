package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.enums.EstadoSolicitudServicio;

@Component
public class SolicitudServicioMapper {

    private final ServicioMapper servicioMapper;

    public SolicitudServicioMapper(ServicioMapper servicioMapper) {
        this.servicioMapper = servicioMapper;
    }

    public SolicitudServicioEntity toEntity(SolicitudServicioRequest request) {

        SolicitudServicioEntity entity = new SolicitudServicioEntity();

        entity.setEstado(EstadoSolicitudServicio.PENDIENTE);
        entity.setObservaciones(request.getObservaciones());

        entity.setFechaSolicitud(LocalDateTime.now());

        return entity;
    }

    public SolicitudServicioResponse toResponse(SolicitudServicioEntity entity) {

        SolicitudServicioResponse response = new SolicitudServicioResponse();

        response.setIdSolicitud(entity.getIdSolicitud());

        if (entity.getReserva() != null) {
            response.setIdReserva(entity.getReserva().getIdReserva());
        }

        response.setEstado(entity.getEstado() != null ? entity.getEstado().name() : null);
        response.setFechaSolicitud(entity.getFechaSolicitud());
        response.setObservaciones(entity.getObservaciones());
        response.setCostoTotal(entity.getCostoTotal());

        if (entity.getServicio() != null) {
            response.setServicio(servicioMapper.toResponse(entity.getServicio()));
        }

        return response;
    }
}
