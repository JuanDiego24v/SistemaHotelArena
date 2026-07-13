package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudAeropuertoRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudAeropuertoMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudAeropuertoEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudAeropuertoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudAeropuertoResponse;

@Service
@Transactional
public class SolicitudAeropuertoService implements ProcesadorDetalleSolicitud<SolicitudAeropuertoRequest, SolicitudAeropuertoResponse> {

    private final SolicitudAeropuertoRepository repository;
    private final SolicitudAeropuertoMapper mapper;

    public SolicitudAeropuertoService(SolicitudAeropuertoRepository repository, SolicitudAeropuertoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "AEROPUERTO";
    }

    @Override
    public void procesarCreacion(SolicitudAeropuertoRequest request, SolicitudServicioEntity base) {
        SolicitudAeropuertoEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudAeropuertoResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
