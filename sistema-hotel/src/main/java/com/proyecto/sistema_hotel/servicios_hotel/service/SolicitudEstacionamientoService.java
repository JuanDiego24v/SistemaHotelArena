package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudEstacionamientoRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudEstacionamientoMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudEstacionamientoEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudEstacionamientoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudEstacionamientoResponse;

@Service
@Transactional
public class SolicitudEstacionamientoService implements ProcesadorDetalleSolicitud<SolicitudEstacionamientoRequest, SolicitudEstacionamientoResponse> {

    private final SolicitudEstacionamientoRepository repository;
    private final SolicitudEstacionamientoMapper mapper;

    public SolicitudEstacionamientoService(SolicitudEstacionamientoRepository repository, SolicitudEstacionamientoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "ESTACIONAMIENTO";
    }

    @Override
    public void procesarCreacion(SolicitudEstacionamientoRequest request, SolicitudServicioEntity base) {
        SolicitudEstacionamientoEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudEstacionamientoResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
