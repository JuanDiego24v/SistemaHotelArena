package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudEventoRepository
        extends JpaRepository<SolicitudEventoEntity, Long> {
    java.util.Optional<SolicitudEventoEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

