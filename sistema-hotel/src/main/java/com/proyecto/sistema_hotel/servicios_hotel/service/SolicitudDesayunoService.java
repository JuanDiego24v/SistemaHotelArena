package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudDesayunoRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudDesayunoMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudDesayunoEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudDesayunoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudDesayunoResponse;

@Service
@Transactional
public class SolicitudDesayunoService implements ProcesadorDetalleSolicitud<SolicitudDesayunoRequest, SolicitudDesayunoResponse> {

    private final SolicitudDesayunoRepository repository;
    private final SolicitudDesayunoMapper mapper;

    public SolicitudDesayunoService(SolicitudDesayunoRepository repository, SolicitudDesayunoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "DESAYUNO";
    }

    @Override
    public void procesarCreacion(SolicitudDesayunoRequest request, SolicitudServicioEntity base) {
        SolicitudDesayunoEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudDesayunoResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
