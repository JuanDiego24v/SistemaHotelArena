package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudGimnasioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudGimnasioRepository
        extends JpaRepository<SolicitudGimnasioEntity, Long> {
    java.util.Optional<SolicitudGimnasioEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

