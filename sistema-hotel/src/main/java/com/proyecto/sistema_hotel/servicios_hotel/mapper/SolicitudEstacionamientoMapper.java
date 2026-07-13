package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudEstacionamientoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudEstacionamientoResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudEstacionamientoEntity;

@Component
public class SolicitudEstacionamientoMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudEstacionamientoMapper(
            SolicitudServicioMapper solicitudServicioMapper) {

        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudEstacionamientoEntity toEntity(
            SolicitudEstacionamientoRequest request) {

        SolicitudEstacionamientoEntity entity = new SolicitudEstacionamientoEntity();

        entity.setFechaInicio(
                request.getFechaInicio());

        entity.setFechaFin(
                request.getFechaFin());

        entity.setTipoVehiculo(
                request.getTipoVehiculo());

        entity.setPlacaVehiculo(
                request.getPlacaVehiculo());

        return entity;
    }

    public SolicitudEstacionamientoResponse toResponse(
            SolicitudEstacionamientoEntity entity) {

        SolicitudEstacionamientoResponse response = new SolicitudEstacionamientoResponse();

        response.setIdSolicitud(
                entity.getIdSolicitud());

        response.setFechaInicio(
                entity.getFechaInicio());

        response.setFechaFin(
                entity.getFechaFin());

        response.setTipoVehiculo(
                entity.getTipoVehiculo());

        response.setPlacaVehiculo(
                entity.getPlacaVehiculo());
return response;
    }
}

