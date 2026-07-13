package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.CategoriaServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.CategoriaServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.CategoriaServicioEntity;

@Component
public class CategoriaServicioMapper {

    public CategoriaServicioEntity toEntity(CategoriaServicioRequest request) {

        CategoriaServicioEntity entity = new CategoriaServicioEntity();

        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());

        return entity;
    }

    public CategoriaServicioResponse toResponse(
            CategoriaServicioEntity entity) {

        CategoriaServicioResponse response = new CategoriaServicioResponse();

        response.setIdCategoria(entity.getIdCategoria());
        response.setNombre(entity.getNombre());
        response.setDescripcion(entity.getDescripcion());

        return response;
    }
}
