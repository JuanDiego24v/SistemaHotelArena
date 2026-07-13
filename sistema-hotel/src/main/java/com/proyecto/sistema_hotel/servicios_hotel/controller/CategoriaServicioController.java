package com.proyecto.sistema_hotel.servicios_hotel.controller;

import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.CategoriaServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.CategoriaServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.service.CategoriaServicioService;

@RestController
@RequestMapping("/api/v1/categorias-servicio")
public class CategoriaServicioController {

    private final CategoriaServicioService categoriaServicioService;

    public CategoriaServicioController(
            CategoriaServicioService categoriaServicioService) {
        this.categoriaServicioService = categoriaServicioService;
    }

    // RF37
    @GetMapping
    public ResponseEntity<List<CategoriaServicioResponse>> listar() {
        return ResponseEntity.ok(categoriaServicioService.listar());
    }

    // RF38
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaServicioResponse> obtenerPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                categoriaServicioService.obtenerPorId(id));
    }

    // RF62
    @PostMapping
    public ResponseEntity<CategoriaServicioResponse> registrar(
            @RequestBody CategoriaServicioRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(categoriaServicioService.crear(request));
    }

    // RF63
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaServicioResponse> actualizar(
            @PathVariable Long id,
            @RequestBody CategoriaServicioRequest request) {

        return ResponseEntity.ok(
                categoriaServicioService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        categoriaServicioService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
