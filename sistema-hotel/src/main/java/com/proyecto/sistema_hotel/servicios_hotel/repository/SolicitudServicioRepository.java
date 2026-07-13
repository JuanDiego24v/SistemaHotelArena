package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.enums.EstadoSolicitudServicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SolicitudServicioRepository
        extends JpaRepository<SolicitudServicioEntity, Long> {

    List<SolicitudServicioEntity> findByReservaIdReserva(Long idReserva);

    List<SolicitudServicioEntity> findByEstado(EstadoSolicitudServicio estado);

    List<SolicitudServicioEntity> findByServicioIdServicio(Long idServicio);

    List<SolicitudServicioEntity> findByEstadoAndFechaSolicitudBefore(
            EstadoSolicitudServicio estado,
            LocalDateTime fechaLimite);

    List<SolicitudServicioEntity> findByReservaClienteIdCliente(Long idCliente);
}