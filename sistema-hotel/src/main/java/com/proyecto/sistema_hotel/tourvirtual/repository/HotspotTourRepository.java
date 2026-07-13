package com.proyecto.sistema_hotel.tourvirtual.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.sistema_hotel.tourvirtual.entity.HotspotTourEntity;
import java.util.List;

public interface HotspotTourRepository extends JpaRepository<HotspotTourEntity, Long> {
    List<HotspotTourEntity> findByEscenaIdEscena(Long idEscena);
}
