package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudLavanderiaRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudLavanderiaMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudLavanderiaEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudLavanderiaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudLavanderiaResponse;

@Service
@Transactional
public class SolicitudLavanderiaService implements ProcesadorDetalleSolicitud<SolicitudLavanderiaRequest, SolicitudLavanderiaResponse> {

    private final SolicitudLavanderiaRepository repository;
    private final SolicitudLavanderiaMapper mapper;

    public SolicitudLavanderiaService(SolicitudLavanderiaRepository repository, SolicitudLavanderiaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "LAVANDERIA";
    }

    @Override
    public void procesarCreacion(SolicitudLavanderiaRequest request, SolicitudServicioEntity base) {
        SolicitudLavanderiaEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudLavanderiaResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
