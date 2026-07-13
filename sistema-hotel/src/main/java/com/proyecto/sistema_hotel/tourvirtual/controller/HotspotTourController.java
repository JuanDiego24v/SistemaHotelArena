package com.proyecto.sistema_hotel.tourvirtual.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.sistema_hotel.tourvirtual.dto.HotspotTourRequest;
import com.proyecto.sistema_hotel.tourvirtual.dto.HotspotTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.service.HotspotTourService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tour/hotspots")
public class HotspotTourController {

    private final HotspotTourService service;

    public HotspotTourController(HotspotTourService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<HotspotTourResponse> crear(
            @RequestBody HotspotTourRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.crear(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/escena/{idEscena}")
    public ResponseEntity<List<HotspotTourResponse>> listarPorEscena(
            @PathVariable Long idEscena) {

        return ResponseEntity.ok(
                service.listarPorEscena(idEscena));
    }
}
