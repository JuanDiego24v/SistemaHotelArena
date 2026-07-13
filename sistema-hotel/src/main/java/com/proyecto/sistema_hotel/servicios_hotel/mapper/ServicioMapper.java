package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.ServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ConfiguracionServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ServicioEntity;

@Component
public class ServicioMapper {

    private final ConfiguracionServicioMapper configuracionMapper;

    public ServicioMapper(
            ConfiguracionServicioMapper configuracionMapper) {

        this.configuracionMapper = configuracionMapper;
    }

    public ServicioEntity toEntity(
            ServicioRequest request) {

        ServicioEntity entity = new ServicioEntity();

        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());
        entity.setPrecio(request.getPrecio());
        entity.setDisponible(request.getDisponible());
        entity.setRequiereProgramacion(
                request.getRequiereProgramacion());

        // CONFIGURACIÓN INTEGRADA (Si requiere programación y se envían los minutos)
        if (Boolean.TRUE.equals(request.getRequiereProgramacion()) &&
                request.getMinutosMinimos() != null && request.getMinutosMaximos() != null) {

            ConfiguracionServicioEntity config = new ConfiguracionServicioEntity();
            config.setServicio(entity);
            config.setMinutosMinimos(request.getMinutosMinimos());
            config.setMinutosMaximos(request.getMinutosMaximos());
            entity.setConfiguracion(config); // config se guarda en BD por la relación cascade = CascadeType.ALL
        }

        return entity;
    }

    public ServicioResponse toResponse(
            ServicioEntity entity) {

        ServicioResponse response = new ServicioResponse();

        response.setIdServicio(entity.getIdServicio());
        response.setNombre(entity.getNombre());
        response.setDescripcion(entity.getDescripcion());
        response.setPrecio(entity.getPrecio());
        response.setDisponible(entity.getDisponible());
        response.setRequiereProgramacion(
                entity.getRequiereProgramacion());

        // CATEGORÍA
        if (entity.getCategoria() != null) {

            response.setIdCategoria(
                    entity.getCategoria().getIdCategoria());

            response.setCategoria(
                    entity.getCategoria().getNombre());
        }

        // CONFIGURACIÓN (Aplanada en ServicioResponse)
        if (entity.getConfiguracion() != null) {
            response.setMinutosMinimos(entity.getConfiguracion().getMinutosMinimos());
            response.setMinutosMaximos(entity.getConfiguracion().getMinutosMaximos());
        }

        return response;
    }
}