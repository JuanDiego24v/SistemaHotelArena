package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudDesayunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudDesayunoRepository
        extends JpaRepository<SolicitudDesayunoEntity, Long> {
    java.util.Optional<SolicitudDesayunoEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

