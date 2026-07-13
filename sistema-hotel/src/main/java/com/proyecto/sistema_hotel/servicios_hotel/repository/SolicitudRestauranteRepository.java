package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudRestauranteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudRestauranteRepository
        extends JpaRepository<SolicitudRestauranteEntity, Long> {
    java.util.Optional<SolicitudRestauranteEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

