package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudPlanchadoRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudPlanchadoMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudPlanchadoEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudPlanchadoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudPlanchadoResponse;

@Service
@Transactional
public class SolicitudPlanchadoService implements ProcesadorDetalleSolicitud<SolicitudPlanchadoRequest, SolicitudPlanchadoResponse> {

    private final SolicitudPlanchadoRepository repository;
    private final SolicitudPlanchadoMapper mapper;

    public SolicitudPlanchadoService(SolicitudPlanchadoRepository repository, SolicitudPlanchadoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "PLANCHADO";
    }

    @Override
    public void procesarCreacion(SolicitudPlanchadoRequest request, SolicitudServicioEntity base) {
        SolicitudPlanchadoEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudPlanchadoResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
