package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudSpaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudSpaResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudSpaEntity;

@Component
public class SolicitudSpaMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudSpaMapper(SolicitudServicioMapper solicitudServicioMapper) {
        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudSpaEntity toEntity(SolicitudSpaRequest request) {

        SolicitudSpaEntity entity = new SolicitudSpaEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
        entity.setTipoServicio(request.getTipoServicio());
        entity.setCantidadPersonas(request.getCantidadPersonas());

        return entity;
    }

    public SolicitudSpaResponse toResponse(SolicitudSpaEntity entity) {

        SolicitudSpaResponse response = new SolicitudSpaResponse();

        response.setIdSolicitud(entity.getIdSolicitud());
        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());
        response.setTipoServicio(entity.getTipoServicio());
        response.setCantidadPersonas(entity.getCantidadPersonas());
return response;
    }
}

