package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudRoomServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudRoomServiceRepository
        extends JpaRepository<SolicitudRoomServiceEntity, Long> {
    java.util.Optional<SolicitudRoomServiceEntity> findBySolicitudServicio_IdSolicitud(Long idSolicitud);
}

