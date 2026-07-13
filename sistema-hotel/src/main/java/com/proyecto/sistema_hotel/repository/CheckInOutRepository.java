package com.proyecto.sistema_hotel.repository;

import com.proyecto.sistema_hotel.entity.CheckInOutEntity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CheckInOutRepository extends JpaRepository<CheckInOutEntity, Long> {

    Optional<CheckInOutEntity> findByReserva_IdReserva(Long idReserva);

    boolean existsByReserva_IdReserva(Long idReserva);
}