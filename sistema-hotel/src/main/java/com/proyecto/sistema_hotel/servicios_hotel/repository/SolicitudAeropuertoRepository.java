package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudAeropuertoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudAeropuertoRepository
        extends JpaRepository<SolicitudAeropuertoEntity, Long> {
    java.util.Optional<SolicitudAeropuertoEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

