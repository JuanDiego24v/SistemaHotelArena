package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudPiscinaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudPiscinaRepository
        extends JpaRepository<SolicitudPiscinaEntity, Long> {
    java.util.Optional<SolicitudPiscinaEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

