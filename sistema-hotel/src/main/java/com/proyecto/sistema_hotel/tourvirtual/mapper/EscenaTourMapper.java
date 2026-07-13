package com.proyecto.sistema_hotel.tourvirtual.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourRequest;
import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.entity.EscenaTourEntity;

@Component
public class EscenaTourMapper {
    private final HotspotTourMapper hotspotMapper;

    public EscenaTourMapper(HotspotTourMapper hotspotMapper) {
        this.hotspotMapper = hotspotMapper;
    }

    public EscenaTourEntity toEntity(
            EscenaTourRequest request) {

        if (request == null) {
            return null;
        }

        EscenaTourEntity entity = new EscenaTourEntity();

        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());
        entity.setImagen360(request.getImagen360());
        entity.setPiso(request.getPiso());

        return entity;
    }

    public EscenaTourResponse toResponse(
            EscenaTourEntity entity) {

        if (entity == null) {
            return null;
        }

        EscenaTourResponse response = new EscenaTourResponse();

        response.setIdEscena(entity.getIdEscena());
        response.setNombre(entity.getNombre());
        response.setDescripcion(entity.getDescripcion());
        response.setImagen360(entity.getImagen360());
        response.setPiso(entity.getPiso());
        response.setActiva(entity.getActiva());

        if (entity.getHotspots() != null) {

            response.setHotspots(
                    hotspotMapper.toResponseList(
                            entity.getHotspots()));
        }

        return response;
    }

    public List<EscenaTourResponse> toResponseList(List<EscenaTourEntity> entities) {
        return entities.stream().map(this::toResponse).toList();
    }
}
