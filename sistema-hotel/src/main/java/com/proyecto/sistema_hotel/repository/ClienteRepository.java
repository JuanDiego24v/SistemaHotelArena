package com.proyecto.sistema_hotel.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.proyecto.sistema_hotel.entity.ClienteEntity;
import com.proyecto.sistema_hotel.entity.ReservaEntity;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {

    Optional<ClienteEntity> findByCorreo(String correo);

    Optional<ClienteEntity> findByDocumento(String documento);

    // RF52
    @Query("""
                SELECT c FROM ClienteEntity c
                WHERE (:query IS NULL OR LOWER(c.nombre) LIKE LOWER(CONCAT('%', :query, '%'))
                    OR LOWER(c.apellido) LIKE LOWER(CONCAT('%', :query, '%'))
                    OR LOWER(c.documento) LIKE LOWER(CONCAT('%', :query, '%'))
                    OR LOWER(c.correo) LIKE LOWER(CONCAT('%', :query, '%')))
            """)
    List<ClienteEntity> buscarClientes(@Param("query") String query);

    List<ReservaEntity> findByIdCliente(Long idCliente);
}
