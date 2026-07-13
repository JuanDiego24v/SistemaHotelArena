package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudLimpiezaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudLimpiezaRepository
        extends JpaRepository<SolicitudLimpiezaEntity, Long> {
    java.util.Optional<SolicitudLimpiezaEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

