package com.proyecto.sistema_hotel.tourvirtual.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.tourvirtual.dto.HotspotTourRequest;
import com.proyecto.sistema_hotel.tourvirtual.dto.HotspotTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.entity.HotspotTourEntity;

@Component
public class HotspotTourMapper {
    public HotspotTourEntity toEntity(
            HotspotTourRequest request) {

        if (request == null) {
            return null;
        }

        HotspotTourEntity entity = new HotspotTourEntity();

        entity.setTexto(request.getTexto());
        entity.setPitch(request.getPitch());
        entity.setYaw(request.getYaw());
        entity.setTipo(request.getTipo());

        return entity;
    }

    public HotspotTourResponse toResponse(
            HotspotTourEntity entity) {

        if (entity == null) {
            return null;
        }

        HotspotTourResponse response = new HotspotTourResponse();

        response.setIdHotspot(entity.getIdHotspot());
        response.setTexto(entity.getTexto());
        response.setPitch(entity.getPitch());
        response.setYaw(entity.getYaw());
        response.setTipo(entity.getTipo());

        if (entity.getEscenaDestino() != null) {

            response.setIdEscenaDestino(
                    entity.getEscenaDestino().getIdEscena());

            response.setNombreEscenaDestino(
                    entity.getEscenaDestino().getNombre());
        }

        return response;
    }

    public List<HotspotTourResponse> toResponseList(
            List<HotspotTourEntity> entities) {

        return entities.stream()
                .map(this::toResponse)
                .toList();
    }
}
