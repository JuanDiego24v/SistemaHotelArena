package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudPlanchadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudPlanchadoRepository
        extends JpaRepository<SolicitudPlanchadoEntity, Long> {
    java.util.Optional<SolicitudPlanchadoEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

