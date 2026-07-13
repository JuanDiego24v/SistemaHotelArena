package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudEventoRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudEventoMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudEventoEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudEventoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudEventoResponse;

@Service
@Transactional
public class SolicitudEventoService implements ProcesadorDetalleSolicitud<SolicitudEventoRequest, SolicitudEventoResponse> {

    private final SolicitudEventoRepository repository;
    private final SolicitudEventoMapper mapper;

    public SolicitudEventoService(SolicitudEventoRepository repository, SolicitudEventoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "EVENTO";
    }

    @Override
    public void procesarCreacion(SolicitudEventoRequest request, SolicitudServicioEntity base) {
        SolicitudEventoEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudEventoResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
