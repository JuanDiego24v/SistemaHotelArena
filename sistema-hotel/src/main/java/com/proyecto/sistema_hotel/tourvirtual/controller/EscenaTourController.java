package com.proyecto.sistema_hotel.tourvirtual.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourRequest;
import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.service.EscenaTourService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tour/escenas")
public class EscenaTourController {

    private final EscenaTourService service;

    public EscenaTourController(EscenaTourService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EscenaTourResponse> crear(
            @RequestBody EscenaTourRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EscenaTourResponse> actualizar(
            @PathVariable Long id,
            @RequestBody EscenaTourRequest request) {

        return ResponseEntity.ok(
                service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<EscenaTourResponse>> listar() {

        return ResponseEntity.ok(
                service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EscenaTourResponse> obtenerPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.obtenerPorId(id));
    }
}
