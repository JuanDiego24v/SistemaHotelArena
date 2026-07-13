package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudRoomServiceRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudRoomServiceMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudRoomServiceEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudRoomServiceRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudRoomServiceResponse;

@Service
@Transactional
public class SolicitudRoomServiceService implements ProcesadorDetalleSolicitud<SolicitudRoomServiceRequest, SolicitudRoomServiceResponse> {

    private final SolicitudRoomServiceRepository repository;
    private final SolicitudRoomServiceMapper mapper;

    public SolicitudRoomServiceService(SolicitudRoomServiceRepository repository, SolicitudRoomServiceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "ROOM_SERVICE";
    }

    @Override
    public void procesarCreacion(SolicitudRoomServiceRequest request, SolicitudServicioEntity base) {
        SolicitudRoomServiceEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudRoomServiceResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
