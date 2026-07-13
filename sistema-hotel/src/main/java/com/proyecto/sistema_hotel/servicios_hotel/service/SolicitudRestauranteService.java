package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudRestauranteRepository;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudRestauranteMapper;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudRestauranteEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudRestauranteRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudRestauranteResponse;

@Service
@Transactional
public class SolicitudRestauranteService implements ProcesadorDetalleSolicitud<SolicitudRestauranteRequest, SolicitudRestauranteResponse> {

    private final SolicitudRestauranteRepository repository;
    private final SolicitudRestauranteMapper mapper;

    public SolicitudRestauranteService(SolicitudRestauranteRepository repository, SolicitudRestauranteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public String getTipoServicio() {
        return "RESTAURANTE";
    }

    @Override
    public void procesarCreacion(SolicitudRestauranteRequest request, SolicitudServicioEntity base) {
        SolicitudRestauranteEntity entity = mapper.toEntity(request);
        entity.setSolicitudServicio(base);
        repository.save(entity);
    }

    @Override
    public SolicitudRestauranteResponse obtenerDetalle(SolicitudServicioEntity base) {
        return repository.findBySolicitudServicio_IdSolicitud(base.getIdSolicitud())
                .map(mapper::toResponse)
                .orElse(null);
    }
}
