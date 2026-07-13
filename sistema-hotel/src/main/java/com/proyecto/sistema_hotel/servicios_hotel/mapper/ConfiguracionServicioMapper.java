package com.proyecto.sistema_hotel.servicios_hotel.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.ConfiguracionServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ConfiguracionServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ConfiguracionServicioEntity;

@Component
public class ConfiguracionServicioMapper {

    public ConfiguracionServicioEntity toEntity(
            ConfiguracionServicioRequest request) {

        ConfiguracionServicioEntity entity = new ConfiguracionServicioEntity();

        entity.setMinutosMinimos(request.getMinutosMinimos());
        entity.setMinutosMaximos(request.getMinutosMaximos());

        return entity;
    }

    public ConfiguracionServicioResponse toResponse(
            ConfiguracionServicioEntity entity) {

        ConfiguracionServicioResponse response = new ConfiguracionServicioResponse();

        response.setIdServicio(entity.getIdServicio());
        response.setMinutosMinimos(entity.getMinutosMinimos());
        response.setMinutosMaximos(entity.getMinutosMaximos());

        return response;
    }
}
