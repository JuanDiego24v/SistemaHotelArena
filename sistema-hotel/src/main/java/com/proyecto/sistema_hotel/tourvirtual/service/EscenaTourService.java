package com.proyecto.sistema_hotel.tourvirtual.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourRequest;
import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.entity.EscenaTourEntity;
import com.proyecto.sistema_hotel.tourvirtual.mapper.EscenaTourMapper;
import com.proyecto.sistema_hotel.tourvirtual.repository.EscenaTourRepository;

@Service
@Transactional
public class EscenaTourService {

    private final EscenaTourRepository repository;
    private final EscenaTourMapper mapper;

    public EscenaTourService(
            EscenaTourRepository repository,
            EscenaTourMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    public EscenaTourResponse crear(
            EscenaTourRequest request) {

        EscenaTourEntity entity = mapper.toEntity(request);

        entity.setActiva(true);

        return mapper.toResponse(
                repository.save(entity));
    }

    public EscenaTourResponse actualizar(
            Long id,
            EscenaTourRequest request) {

        EscenaTourEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Escena no encontrada"));

        entity.setNombre(request.getNombre());
        entity.setDescripcion(request.getDescripcion());
        entity.setImagen360(request.getImagen360());
        entity.setPiso(request.getPiso());

        return mapper.toResponse(
                repository.save(entity));
    }

    public void eliminar(Long id) {

        EscenaTourEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Escena no encontrada"));

        repository.delete(entity);
    }

    @Transactional(readOnly = true)
    public List<EscenaTourResponse> listar() {

        return mapper.toResponseList(
                repository.findAll());
    }

    @Transactional(readOnly = true)
    public EscenaTourResponse obtenerPorId(
            Long id) {

        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException(
                        "Escena no encontrada"));
    }
}
