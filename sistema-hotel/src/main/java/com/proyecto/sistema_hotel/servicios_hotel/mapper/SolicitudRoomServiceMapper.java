package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudRoomServiceRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudRoomServiceResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudRoomServiceEntity;

@Component
public class SolicitudRoomServiceMapper {

    private final SolicitudServicioMapper solicitudServicioMapper;

    public SolicitudRoomServiceMapper(SolicitudServicioMapper solicitudServicioMapper) {
        this.solicitudServicioMapper = solicitudServicioMapper;
    }

    public SolicitudRoomServiceEntity toEntity(SolicitudRoomServiceRequest request) {

        SolicitudRoomServiceEntity entity = new SolicitudRoomServiceEntity();

        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
        entity.setProductos(request.getProductos());
        entity.setCantidad(request.getCantidad());

        return entity;
    }

    public SolicitudRoomServiceResponse toResponse(SolicitudRoomServiceEntity entity) {

        SolicitudRoomServiceResponse response = new SolicitudRoomServiceResponse();

        response.setIdSolicitud(entity.getIdSolicitud());
        response.setFecha(entity.getFecha());
        response.setHora(entity.getHora());
        response.setProductos(entity.getProductos());
        response.setCantidad(entity.getCantidad());
return response;
    }
}

