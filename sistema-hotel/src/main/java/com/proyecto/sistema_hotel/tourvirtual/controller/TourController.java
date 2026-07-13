package com.proyecto.sistema_hotel.tourvirtual.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.proyecto.sistema_hotel.tourvirtual.dto.EscenaTourResponse;
import com.proyecto.sistema_hotel.tourvirtual.service.TourService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tour")
public class TourController {

    private final TourService tourService;

    public TourController(
            TourService tourService) {

        this.tourService = tourService;
    }

    @GetMapping
    public ResponseEntity<List<EscenaTourResponse>> obtenerRecorridoCompleto() {

        return ResponseEntity.ok(
                tourService.obtenerRecorridoCompleto());
    }
}