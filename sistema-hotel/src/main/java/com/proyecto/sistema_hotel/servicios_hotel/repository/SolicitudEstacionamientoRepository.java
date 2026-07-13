package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudEstacionamientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudEstacionamientoRepository
        extends JpaRepository<SolicitudEstacionamientoEntity, Long> {
    java.util.Optional<SolicitudEstacionamientoEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

