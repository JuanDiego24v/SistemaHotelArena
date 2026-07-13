package com.proyecto.sistema_hotel.servicios_hotel.repository;

import com.proyecto.sistema_hotel.servicios_hotel.entity.ConfiguracionServicioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfiguracionServicioRepository
        extends JpaRepository<ConfiguracionServicioEntity, Long> {
}