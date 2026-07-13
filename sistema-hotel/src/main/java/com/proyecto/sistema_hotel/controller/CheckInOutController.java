package com.proyecto.sistema_hotel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.sistema_hotel.dto.CheckInOut.CheckInRequest;
import com.proyecto.sistema_hotel.dto.CheckInOut.CheckOutRequest;
import com.proyecto.sistema_hotel.dto.CheckInOut.CheckInOutResponse;
import com.proyecto.sistema_hotel.service.CheckInOutService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/check")
public class CheckInOutController {

    private final CheckInOutService service;

    public CheckInOutController(CheckInOutService service) {

        this.service = service;
    }

    @PostMapping("/in")
    public ResponseEntity<CheckInOutResponse> registrarCheckIn(
            @Valid @RequestBody CheckInRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.registrarCheckIn(request));
    }

    @PostMapping("/out")
    public ResponseEntity<CheckInOutResponse> registrarCheckOut(
            @Valid @RequestBody CheckOutRequest request) {

        return ResponseEntity.ok(
                service.registrarCheckOut(request));
    }

    @GetMapping("/reserva/{idReserva}")
    public ResponseEntity<CheckInOutResponse> obtenerPorReserva(
            @PathVariable Long idReserva) {

        return ResponseEntity.ok(
                service.obtenerPorReserva(idReserva));
    }

    @GetMapping("/{idCheck}")
    public ResponseEntity<CheckInOutResponse> obtenerPorId(
            @PathVariable Long idCheck) {

        return ResponseEntity.ok(
                service.obtenerPorId(idCheck));
    }
}