package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudLimpiezaRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudLimpiezaMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudLimpiezaEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudLimpiezaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudLimpiezaResponse;

@Service
@Transactional
public class SolicitudLimpiezaService implements ProcesadorDetalleSolicitud<SolicitudLimpiezaRequest, SolicitudLimpiezaResponse> {

    private final SolicitudLimpiezaRepository repository;
    private final SolicitudLimpiezaMapper mapper;

    public SolicitudLimpiezaService(SolicitudLimpiezaRepository repository, SolicitudLimpiezaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "LIMPIEZA";
    }

    @Override
    public void procesarCreacion(SolicitudLimpiezaRequest request, SolicitudServicioEntity base) {
        SolicitudLimpiezaEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudLimpiezaResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
