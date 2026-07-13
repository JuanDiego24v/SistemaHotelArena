package com.proyecto.sistema_hotel.servicios_hotel.controller;

import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.ConfiguracionServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ConfiguracionServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.service.ConfiguracionServicioService;

@RestController
@RequestMapping("/api/v1/configuracion-servicios")
public class ConfiguracionServicioController {

    private final ConfiguracionServicioService configuracionServicioService;

    public ConfiguracionServicioController(
            ConfiguracionServicioService configuracionServicioService) {
        this.configuracionServicioService = configuracionServicioService;
    }

    // RF37
    @GetMapping
    public ResponseEntity<List<ConfiguracionServicioResponse>> listar() {
        return ResponseEntity.ok(configuracionServicioService.listar());
    }

    // RF39
    @GetMapping("/{idServicio}")
    public ResponseEntity<ConfiguracionServicioResponse> obtenerPorServicio(
            @PathVariable Long idServicio) {
        return ResponseEntity.ok(configuracionServicioService.obtenerPorServicio(idServicio));
    }

    // RF66 + RF67
    @PostMapping("/{idServicio}")
    public ResponseEntity<ConfiguracionServicioResponse> registrar(
            @PathVariable Long idServicio,
            @RequestBody ConfiguracionServicioRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(configuracionServicioService.crear(idServicio, request));
    }

    // RF66 + RF67
    @PutMapping("/{idServicio}")
    public ResponseEntity<ConfiguracionServicioResponse> actualizar(
            @PathVariable Long idServicio,
            @RequestBody ConfiguracionServicioRequest request) {
        return ResponseEntity.ok(configuracionServicioService.actualizar(idServicio, request));
    }

    @DeleteMapping("/{idServicio}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long idServicio) {
        configuracionServicioService.eliminar(idServicio);
        return ResponseEntity.noContent().build();
    }
}