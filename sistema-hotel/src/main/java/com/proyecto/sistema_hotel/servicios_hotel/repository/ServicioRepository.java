package com.proyecto.sistema_hotel.servicios_hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.ServicioEntity;

import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository
        extends JpaRepository<ServicioEntity, Long> {

    List<ServicioEntity> findByDisponibleTrue();

    List<ServicioEntity> findByCategoriaIdCategoria(Long idCategoria);

    List<ServicioEntity> findByNombreContainingIgnoreCase(String nombre);
}