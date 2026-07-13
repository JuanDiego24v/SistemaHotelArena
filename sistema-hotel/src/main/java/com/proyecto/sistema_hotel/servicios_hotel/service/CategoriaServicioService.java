package com.proyecto.sistema_hotel.servicios_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.CategoriaServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.CategoriaServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.CategoriaServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.CategoriaServicioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.repository.CategoriaServicioRepository;

@Service
@Transactional
public class CategoriaServicioService {

    private final CategoriaServicioRepository repository;
    private final CategoriaServicioMapper mapper;

    public CategoriaServicioService(
            CategoriaServicioRepository repository,
            CategoriaServicioMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    // CREAR CATEGORÍA
    public CategoriaServicioResponse crear(
            CategoriaServicioRequest request) {

        validarRequest(request);

        CategoriaServicioEntity entity = mapper.toEntity(request);

        CategoriaServicioEntity guardada = repository.save(entity);

        return mapper.toResponse(guardada);
    }

    // LISTAR TODAS LAS CATEGORÍAS
    @Transactional(readOnly = true)
    public List<CategoriaServicioResponse> listar() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // OBTENER POR ID
    @Transactional(readOnly = true)
    public CategoriaServicioResponse obtenerPorId(
            Long idCategoria) {

        CategoriaServicioEntity entity = obtenerEntidad(idCategoria);

        return mapper.toResponse(entity);
    }

    // ACTUALIZAR
    public CategoriaServicioResponse actualizar(
            Long idCategoria,
            CategoriaServicioRequest request) {

        validarRequest(request);

        CategoriaServicioEntity entity = obtenerEntidad(idCategoria);

        entity.setNombre(request.getNombre());
        entity.setDescripcion(
                request.getDescripcion());

        CategoriaServicioEntity actualizada = repository.save(entity);

        return mapper.toResponse(actualizada);
    }

    // ELIMINAR
    public void eliminar(Long idCategoria) {

        CategoriaServicioEntity entity = obtenerEntidad(idCategoria);

        repository.delete(entity);
    }

    // MÉTODOS PRIVADOS
    private CategoriaServicioEntity obtenerEntidad(
            Long idCategoria) {

        return repository.findById(idCategoria)
                .orElseThrow(() -> new RuntimeException(
                        "Categoría de servicio no encontrada"));
    }

    private void validarRequest(
            CategoriaServicioRequest request) {

        if (request.getNombre() == null
                || request.getNombre().isBlank()) {

            throw new RuntimeException(
                    "El nombre es obligatorio");
        }
    }
}
