package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudLavanderiaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudLavanderiaRepository
        extends JpaRepository<SolicitudLavanderiaEntity, Long> {
    java.util.Optional<SolicitudLavanderiaEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

