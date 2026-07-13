package com.proyecto.sistema_hotel.servicios_hotel.controller;

import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.enums.EstadoSolicitudServicio;
import com.proyecto.sistema_hotel.servicios_hotel.service.SolicitudServicioService;

@RestController
@RequestMapping("/api/v1/solicitudes-servicio")
public class SolicitudServicioController {

        private final SolicitudServicioService solicitudServicioService;

        public SolicitudServicioController(
                        SolicitudServicioService solicitudServicioService) {

                this.solicitudServicioService = solicitudServicioService;
        }

        // CLIENTE
        // RF46
        @PostMapping
        public ResponseEntity<SolicitudServicioResponse> crearSolicitud(
                        @RequestBody SolicitudServicioRequest request) {

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(solicitudServicioService.crearSolicitud(request));
        }

        // RF46
        @GetMapping("/mis-solicitudes")
        public ResponseEntity<List<SolicitudServicioResponse>> obtenerMisSolicitudes() {

                return ResponseEntity.ok(
                                solicitudServicioService.obtenerSolicitudesDelCliente());
        }

        // RF46
        @GetMapping("/{idSolicitud}")
        public ResponseEntity<SolicitudServicioResponse> obtenerSolicitudPorId(
                        @PathVariable Long idSolicitud) {

                return ResponseEntity.ok(
                                solicitudServicioService.obtenerSolicitudPorId(idSolicitud));
        }

        // RF47
        @PutMapping("/{idSolicitud}/cancelar")
        public ResponseEntity<SolicitudServicioResponse> cancelarSolicitud(
                        @PathVariable Long idSolicitud) {

                return ResponseEntity.ok(
                                solicitudServicioService.cancelarSolicitud(idSolicitud));
        }

        // RF48
        @GetMapping("/{idSolicitud}/validar-tiempo")
        public ResponseEntity<Boolean> validarTiempoSolicitud(
                        @PathVariable Long idSolicitud) {

                return ResponseEntity.ok(
                                solicitudServicioService.validarTiempoSolicitud(idSolicitud));
        }

        // RF49
        @PutMapping("/cancelar-expiradas")
        public ResponseEntity<Void> cancelarSolicitudesExpiradas() {

                solicitudServicioService.cancelarSolicitudesExpiradas();

                return ResponseEntity.ok().build();
        }

        // =========================================================
        // RECEPCIONISTA
        // =========================================================

        // RF53
        @GetMapping("/pendientes")
        public ResponseEntity<List<SolicitudServicioResponse>> obtenerSolicitudesPendientes() {

                return ResponseEntity.ok(
                                solicitudServicioService.obtenerSolicitudesPendientes());
        }

        // RF54
        @GetMapping("/detalle/{idSolicitud}")
        public ResponseEntity<SolicitudServicioResponse> obtenerDetalleSolicitud(
                        @PathVariable Long idSolicitud) {

                return ResponseEntity.ok(
                                solicitudServicioService.obtenerSolicitudPorId(idSolicitud));
        }

        // RF55
        @PutMapping("/{idSolicitud}/aceptar")
        public ResponseEntity<SolicitudServicioResponse> aceptarSolicitud(
                        @PathVariable Long idSolicitud) {

                return ResponseEntity.ok(
                                solicitudServicioService.aceptarSolicitud(idSolicitud));
        }

        // RF56
        @PutMapping("/{idSolicitud}/rechazar")
        public ResponseEntity<SolicitudServicioResponse> rechazarSolicitud(
                        @PathVariable Long idSolicitud) {

                return ResponseEntity.ok(
                                solicitudServicioService.rechazarSolicitud(idSolicitud));
        }

        // RF57
        @PutMapping("/{idSolicitud}/estado")
        public ResponseEntity<SolicitudServicioResponse> actualizarEstado(
                        @PathVariable Long idSolicitud,
                        @RequestParam EstadoSolicitudServicio estado) {

                return ResponseEntity.ok(
                                solicitudServicioService.actualizarEstado(
                                                idSolicitud,
                                                estado));
        }
}
