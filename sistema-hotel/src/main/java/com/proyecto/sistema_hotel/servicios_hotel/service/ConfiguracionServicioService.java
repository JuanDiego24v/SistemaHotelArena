package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.ConfiguracionServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ConfiguracionServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ConfiguracionServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.ConfiguracionServicioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.repository.ConfiguracionServicioRepository;
import com.proyecto.sistema_hotel.servicios_hotel.repository.ServicioRepository;

@Service
@Transactional
public class ConfiguracionServicioService {

    private final ConfiguracionServicioRepository repository;
    private final ServicioRepository servicioRepository;
    private final ConfiguracionServicioMapper mapper;

    public ConfiguracionServicioService(
            ConfiguracionServicioRepository repository,
            ServicioRepository servicioRepository,
            ConfiguracionServicioMapper mapper) {

        this.repository = repository;
        this.servicioRepository = servicioRepository;
        this.mapper = mapper;
    }

    // CREAR CONFIGURACIÓN
    public ConfiguracionServicioResponse crear(
            Long idServicio,
            ConfiguracionServicioRequest request) {

        validarRequest(request);

        if (repository.existsById(idServicio)) {
            throw new RuntimeException(
                    "El servicio ya tiene configuración");
        }

        ServicioEntity servicio = obtenerServicio(idServicio);

        ConfiguracionServicioEntity entity = mapper.toEntity(request);

        entity.setServicio(servicio);

        ConfiguracionServicioEntity guardada = repository.save(entity);

        return mapper.toResponse(guardada);
    }

    // LISTAR CONFIGURACIONES
    @Transactional(readOnly = true)
    public List<ConfiguracionServicioResponse> listar() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // OBTENER POR ID SERVICIO
    @Transactional(readOnly = true)
    public ConfiguracionServicioResponse obtenerPorServicio(
            Long idServicio) {

        ConfiguracionServicioEntity entity = obtenerEntidad(idServicio);

        return mapper.toResponse(entity);
    }

    // ACTUALIZAR CONFIGURACIÓN
    public ConfiguracionServicioResponse actualizar(
            Long idServicio,
            ConfiguracionServicioRequest request) {

        ServicioEntity servicio = servicioRepository
                .findById(idServicio)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        ConfiguracionServicioEntity config = servicio.getConfiguracion();

        if (config == null) {
            throw new RuntimeException(
                    "El servicio no tiene configuración");
        }

        config.setMinutosMinimos(
                request.getMinutosMinimos());

        config.setMinutosMaximos(
                request.getMinutosMaximos());

        ConfiguracionServicioEntity actualizada = repository.save(config);

        return mapper.toResponse(actualizada);
    }

    // ELIMINAR CONFIGURACIÓN
    public void eliminar(Long idServicio) {

        ConfiguracionServicioEntity entity = obtenerEntidad(idServicio);

        repository.delete(entity);
    }

    // MÉTODOS PRIVADOS
    private ConfiguracionServicioEntity obtenerEntidad(
            Long idServicio) {

        return repository.findById(idServicio)
                .orElseThrow(() -> new RuntimeException(
                        "Configuración no encontrada"));
    }

    private ServicioEntity obtenerServicio(
            Long idServicio) {

        return servicioRepository.findById(idServicio)
                .orElseThrow(() -> new RuntimeException(
                        "Servicio no encontrado"));
    }

    private void validarRequest(
            ConfiguracionServicioRequest request) {

        if (request.getMinutosMinimos() == null) {
            throw new RuntimeException(
                    "Los minutos mínimos son obligatorios");
        }

        if (request.getMinutosMaximos() == null) {
            throw new RuntimeException(
                    "Los minutos máximos son obligatorios");
        }

        if (request.getMinutosMinimos() < 0) {
            throw new RuntimeException(
                    "Los minutos mínimos no pueden ser negativos");
        }

        if (request.getMinutosMaximos() < 0) {
            throw new RuntimeException(
                    "Los minutos máximos no pueden ser negativos");
        }

        if (request.getMinutosMaximos() < request.getMinutosMinimos()) {

            throw new RuntimeException(
                    "Los minutos máximos no pueden ser menores que los mínimos");
        }
    }
}
