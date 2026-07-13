package com.proyecto.sistema_hotel.servicios_hotel.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.ServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.service.ServicioService;

@RestController
@RequestMapping("/api/v1/servicios")
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(
            ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    // RF37
    @GetMapping
    public ResponseEntity<List<ServicioResponse>> listarServicios() {

        return ResponseEntity.ok(servicioService.listarServicios());
    }

    // RF38
    @GetMapping("/{id}")
    public ResponseEntity<ServicioResponse> obtenerServicio(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                servicioService.obtenerServicioPorId(id));
    }

    // RF39
    @GetMapping("/{id}/configuracion")
    public ResponseEntity<?> obtenerConfiguracionServicio(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                servicioService.obtenerConfiguracionServicio(id));
    }

    // RF45
    @GetMapping("/wifi")
    public ResponseEntity<String> obtenerInformacionWifi() {

        return ResponseEntity.ok(
                servicioService.obtenerInformacionWifi());
    }

    // RF62
    @PostMapping
    public ResponseEntity<ServicioResponse> registrarServicio(
            @RequestBody ServicioRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(servicioService.registrarServicio(request));
    }

    // RF63
    @PutMapping("/{id}")
    public ResponseEntity<ServicioResponse> actualizarServicio(
            @PathVariable Long id,
            @RequestBody ServicioRequest request) {

        return ResponseEntity.ok(
                servicioService.actualizarServicio(id, request));
    }

    // RF64
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<ServicioResponse> desactivarServicio(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                servicioService.desactivarServicio(id));
    }

    // RF64
    @PutMapping("/{id}/activar")
    public ResponseEntity<ServicioResponse> activarServicio(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                servicioService.activarServicio(id));
    }

    // RF65
    @PutMapping("/{id}/gratuito")
    public ResponseEntity<ServicioResponse> convertirAGratuito(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                servicioService.convertirServicioAGratuito(id));
    }

    // RF65
    @PutMapping("/{id}/de-pago")
    public ResponseEntity<ServicioResponse> convertirAPago(
            @PathVariable Long id,
            @RequestParam Double precio) {

        return ResponseEntity.ok(
                servicioService.convertirServicioAPago(id, precio));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarServicio(
            @PathVariable Long id) {

        servicioService.eliminarServicio(id);

        return ResponseEntity.noContent().build();
    }
}