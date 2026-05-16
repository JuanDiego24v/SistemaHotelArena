package com.proyecto.sistema_hotel.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.sistema_hotel.dto.Reserva.CrearReservaRequest;
import com.proyecto.sistema_hotel.dto.Reserva.ReservaResponse;
import com.proyecto.sistema_hotel.service.ReservaService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    // RF15
    @PostMapping
    public ResponseEntity<ReservaResponse> crear(@RequestBody CrearReservaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.crearReserva(request));
    }

    // RF17 (mejor REST)
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ReservaResponse> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelarReserva(id));
    }

    // RF16
    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponse> modificar(
            @PathVariable Long id,
            @RequestBody CrearReservaRequest request) {

        return ResponseEntity.ok(service.modificarReserva(id, request));
    }

    @PutMapping("/{id}/asignar-habitacion")
    public ResponseEntity<ReservaResponse> asignarHabitacion(
            @PathVariable Long id,
            @RequestParam Long idHabitacion) {

        return ResponseEntity.ok(
                service.asignarHabitacion(id, idHabitacion));
    }

    @GetMapping("/mis-reservas")
    public ResponseEntity<List<ReservaResponse>> misReservas() {
        return ResponseEntity.ok(service.obtenerReservasDelCliente());
    }

    // OPERACIONES RECEPCIONISTA
    @PostMapping("/{id}/checkin")
    public ResponseEntity<ReservaResponse> checkIn(@PathVariable Long id) {
        return ResponseEntity.ok(service.registrarCheckIn(id));
    }

    @PostMapping("/{id}/checkout")
    public ResponseEntity<ReservaResponse> checkOut(@PathVariable Long id) {
        return ResponseEntity.ok(service.registrarCheckOut(id));
    }

    @GetMapping("/hoy")
    public ResponseEntity<List<ReservaResponse>> listarHoy() {
        return ResponseEntity.ok(service.listarReservasHoy());
    }

    @GetMapping("/busqueda")
    public ResponseEntity<List<ReservaResponse>> buscar(
            @RequestParam(required = false) String cliente,
            @RequestParam(required = false) String inicio,
            @RequestParam(required = false) String fin,
            @RequestParam(required = false) String estado) {

        java.time.LocalDate fInicio = (inicio != null) ? java.time.LocalDate.parse(inicio) : null;
        java.time.LocalDate fFin = (fin != null) ? java.time.LocalDate.parse(fin) : null;

        return ResponseEntity.ok(service.buscarReservas(cliente, fInicio, fFin, estado));
    }
}