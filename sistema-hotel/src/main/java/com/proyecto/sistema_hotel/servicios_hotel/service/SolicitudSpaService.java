package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudSpaRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudSpaMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudSpaEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudSpaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudSpaResponse;

@Service
@Transactional
public class SolicitudSpaService implements ProcesadorDetalleSolicitud<SolicitudSpaRequest, SolicitudSpaResponse> {

    private final SolicitudSpaRepository repository;
    private final SolicitudSpaMapper mapper;

    public SolicitudSpaService(SolicitudSpaRepository repository, SolicitudSpaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "SPA";
    }

    @Override
    public void procesarCreacion(SolicitudSpaRequest request, SolicitudServicioEntity base) {
        SolicitudSpaEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudSpaResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
