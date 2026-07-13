package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudTaxiEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudTaxiRepository
        extends JpaRepository<SolicitudTaxiEntity, Long> {
    java.util.Optional<SolicitudTaxiEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

