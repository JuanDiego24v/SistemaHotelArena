package com.proyecto.sistema_hotel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.dto.Pagos.PagoResponse;
import com.proyecto.sistema_hotel.dto.Pagos.RegistrarPagoRequest;
import com.proyecto.sistema_hotel.entity.ClienteEntity;
import com.proyecto.sistema_hotel.entity.PagoEntity;
import com.proyecto.sistema_hotel.entity.ReservaEntity;
import com.proyecto.sistema_hotel.enums.EstadoPago;
import com.proyecto.sistema_hotel.enums.EstadoReserva;
import com.proyecto.sistema_hotel.mapper.PagoMapper;
import com.proyecto.sistema_hotel.repository.ClienteRepository;
import com.proyecto.sistema_hotel.repository.PagoRepository;
import com.proyecto.sistema_hotel.repository.ReservaRepository;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.enums.EstadoSolicitudServicio;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudServicioRepository;

import java.time.LocalDateTime;

@Service
@Transactional
public class PagoService {

    private final PagoRepository pagoRepository;
    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final ClienteService clienteService;
    private final PagoMapper mapper;
    private final SolicitudServicioRepository solicitudRepository;

    public PagoService(PagoRepository pagoRepository,
            ReservaRepository reservaRepository,
            ClienteRepository clienteRepository,
            ClienteService clienteService,
            PagoMapper mapper,
            SolicitudServicioRepository solicitudRepository) {
        this.pagoRepository = pagoRepository;
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.clienteService = clienteService;
        this.mapper = mapper;
        this.solicitudRepository = solicitudRepository;
    }

    // RF32 - Registrar pago
    public PagoResponse registrarPago(RegistrarPagoRequest request) {

        validarRequest(request);

        ReservaEntity reserva = obtenerReserva(request.getIdReserva());

        validarReservaPagable(reserva);

        PagoEntity pago = obtenerOCrearPago(reserva);

        EstadoPago estadoPago = simularPago();

        aplicarDatosPago(pago, reserva, request.getMetodoPago(), estadoPago);

        actualizarEstadoReserva(reserva, estadoPago);

        return mapper.toResponse(pagoRepository.save(pago));
    }

    public PagoResponse registrarPagoDesdeStripe(Long reservaId, EstadoPago estadoPago) {

        ReservaEntity reserva = obtenerReserva(reservaId);

        // VALIDAR SI YA ESTÁ PAGADO
        Optional<PagoEntity> existente = pagoRepository.findByReservaIdReserva(reserva.getIdReserva());

        if (existente.isPresent() &&
                existente.get().getEstadoPago() == EstadoPago.PAGADO) {

            throw new RuntimeException("La reserva ya fue pagada");
        }

        PagoEntity pago = existente.orElse(new PagoEntity());

        aplicarDatosPago(pago, reserva, "STRIPE", estadoPago);

        actualizarEstadoReserva(reserva, estadoPago);

        return mapper.toResponse(pagoRepository.save(pago));
    }

    public ReservaEntity obtenerReservaParaPago(Long reservaId) {

        ReservaEntity reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new RuntimeException("No se puede pagar una reserva cancelada");
        }

        return reserva;
    }

    public List<PagoResponse> obtenerPagosDelCliente() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        ClienteEntity cliente = clienteService.obtenerOCrearCliente(email);
        Long idCliente = cliente.getIdCliente();

        List<PagoEntity> pagosReserva = pagoRepository.findByReservaClienteIdCliente(idCliente);
        List<PagoEntity> pagosSolicitud = pagoRepository.findBySolicitudReservaClienteIdCliente(idCliente);

        List<PagoResponse> todos = new java.util.ArrayList<>();
        pagosReserva.stream().map(mapper::toResponse).forEach(todos::add);
        pagosSolicitud.stream().map(mapper::toResponse).forEach(todos::add);

        return todos;
    }

    public SolicitudServicioEntity obtenerSolicitudParaPago(Long solicitudId) {
        SolicitudServicioEntity solicitud = solicitudRepository.findById(solicitudId)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        if (solicitud.getEstado() != EstadoSolicitudServicio.ACEPTADA
                && solicitud.getEstado() != EstadoSolicitudServicio.PENDIENTE) {
            throw new RuntimeException("La solicitud no está en un estado pagable");
        }

        if (solicitud.getCostoTotal() == null || solicitud.getCostoTotal().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Esta solicitud no tiene costo asociado");
        }

        return solicitud;
    }

    public PagoResponse registrarPagoSolicitudDesdeStripe(Long solicitudId, EstadoPago estadoPago) {
        SolicitudServicioEntity solicitud = solicitudRepository.findById(solicitudId)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));

        PagoEntity pago = pagoRepository.findBySolicitudIdSolicitud(solicitudId)
                .orElse(new PagoEntity());

        pago.setSolicitud(solicitud);
        pago.setReserva(null);
        pago.setMonto(solicitud.getCostoTotal());
        pago.setFechaPago(java.time.LocalDateTime.now());
        pago.setEstadoPago(estadoPago);
        pago.setMetodoPago("STRIPE");

        if (estadoPago == EstadoPago.PAGADO) {
            solicitud.setEstado(EstadoSolicitudServicio.CONFIRMADA);
            solicitudRepository.save(solicitud);
        }

        return mapper.toResponse(pagoRepository.save(pago));
    }

    // RF49
    public PagoResponse obtenerPagoPorReserva(Long idReserva) {
        return pagoRepository.findByReservaIdReserva(idReserva)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("No hay registro de pago para esta reserva"));
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================
    private ReservaEntity obtenerReserva(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    private void validarReservaPagable(ReservaEntity reserva) {

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new RuntimeException("No se puede pagar una reserva cancelada");
        }

        Optional<PagoEntity> existente = pagoRepository.findByReservaIdReserva(reserva.getIdReserva());

        if (existente.isPresent() &&
                existente.get().getEstadoPago() == EstadoPago.PAGADO) {

            throw new RuntimeException("La reserva ya fue pagada");
        }
    }

    private PagoEntity obtenerOCrearPago(ReservaEntity reserva) {
        return pagoRepository
                .findByReservaIdReserva(reserva.getIdReserva())
                .orElse(new PagoEntity());
    }

    private void aplicarDatosPago(PagoEntity pago,
            ReservaEntity reserva,
            String metodo,
            EstadoPago estado) {

        pago.setReserva(reserva);
        pago.setMonto(reserva.getCostoTotal());
        pago.setFechaPago(LocalDateTime.now());
        pago.setEstadoPago(estado);
        pago.setMetodoPago(metodo);
    }

    private void actualizarEstadoReserva(ReservaEntity reserva,
            EstadoPago estadoPago) {

        if (estadoPago == EstadoPago.PAGADO) {
            reserva.setEstado(EstadoReserva.CONFIRMADA);
        } else {
            reserva.setEstado(EstadoReserva.PENDIENTE);
        }

        reservaRepository.save(reserva);
    }

    // Simulación pasarela
    private EstadoPago simularPago() {

        double random = Math.random();

        return random < 0.8
                ? EstadoPago.PAGADO
                : EstadoPago.FALLIDO;
    }

    private void validarRequest(RegistrarPagoRequest request) {

        if (request.getIdReserva() == null) {
            throw new RuntimeException("ID de reserva requerido");
        }

        if (request.getMetodoPago() == null || request.getMetodoPago().isBlank()) {
            throw new RuntimeException("Método de pago requerido");
        }
    }
}
