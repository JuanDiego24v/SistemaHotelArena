package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudGimnasioRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudGimnasioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudGimnasioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudGimnasioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudGimnasioResponse;

@Service
@Transactional
public class SolicitudGimnasioService implements ProcesadorDetalleSolicitud<SolicitudGimnasioRequest, SolicitudGimnasioResponse> {

    private final SolicitudGimnasioRepository repository;
    private final SolicitudGimnasioMapper mapper;

    public SolicitudGimnasioService(SolicitudGimnasioRepository repository, SolicitudGimnasioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "GIMNASIO";
    }

    @Override
    public void procesarCreacion(SolicitudGimnasioRequest request, SolicitudServicioEntity base) {
        SolicitudGimnasioEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudGimnasioResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
