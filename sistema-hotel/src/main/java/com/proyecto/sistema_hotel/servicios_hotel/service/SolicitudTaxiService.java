package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudTaxiRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudTaxiMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudTaxiEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudTaxiRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudTaxiResponse;

@Service
@Transactional
public class SolicitudTaxiService implements ProcesadorDetalleSolicitud<SolicitudTaxiRequest, SolicitudTaxiResponse> {

    private final SolicitudTaxiRepository repository;
    private final SolicitudTaxiMapper mapper;

    public SolicitudTaxiService(SolicitudTaxiRepository repository, SolicitudTaxiMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "TAXI";
    }

    @Override
    public void procesarCreacion(SolicitudTaxiRequest request, SolicitudServicioEntity base) {
        SolicitudTaxiEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudTaxiResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
