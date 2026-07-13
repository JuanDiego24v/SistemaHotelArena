package com.proyecto.sistema_hotel.tourvirtual.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.sistema_hotel.tourvirtual.entity.EscenaTourEntity;

public interface EscenaTourRepository extends JpaRepository<EscenaTourEntity, Long> {
    List<EscenaTourEntity> findByActivaTrueOrderByPisoAsc();

    List<EscenaTourEntity> findByActivaTrue();

}
