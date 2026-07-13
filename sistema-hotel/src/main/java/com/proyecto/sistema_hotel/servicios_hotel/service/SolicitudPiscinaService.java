package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudPiscinaRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudPiscinaMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudPiscinaEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudPiscinaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudPiscinaResponse;

@Service
@Transactional
public class SolicitudPiscinaService implements ProcesadorDetalleSolicitud<SolicitudPiscinaRequest, SolicitudPiscinaResponse> {

    private final SolicitudPiscinaRepository repository;
    private final SolicitudPiscinaMapper mapper;

    public SolicitudPiscinaService(SolicitudPiscinaRepository repository, SolicitudPiscinaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "PISCINA";
    }

    @Override
    public void procesarCreacion(SolicitudPiscinaRequest request, SolicitudServicioEntity base) {
        SolicitudPiscinaEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudPiscinaResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
