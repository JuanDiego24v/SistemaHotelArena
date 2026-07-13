package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudBarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudBarRepository
        extends JpaRepository<SolicitudBarEntity, Long> {
    java.util.Optional<SolicitudBarEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

