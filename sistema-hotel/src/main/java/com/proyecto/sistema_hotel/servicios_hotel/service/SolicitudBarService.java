package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudBarRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudBarMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudBarEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudBarRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudBarResponse;

@Service
@Transactional
public class SolicitudBarService implements ProcesadorDetalleSolicitud<SolicitudBarRequest, SolicitudBarResponse> {

    private final SolicitudBarRepository repository;
    private final SolicitudBarMapper mapper;

    public SolicitudBarService(SolicitudBarRepository repository, SolicitudBarMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "BAR";
    }

    @Override
    public void procesarCreacion(SolicitudBarRequest request, SolicitudServicioEntity base) {
        SolicitudBarEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudBarResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
