package com.proyecto.sistema_hotel.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.math.BigDecimal;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.repository.HabitacionRepository;
import com.proyecto.sistema_hotel.repository.ReservaRepository;
import com.proyecto.sistema_hotel.repository.ClienteRepository;
import com.proyecto.sistema_hotel.dto.Reserva.CrearReservaRequest;
import com.proyecto.sistema_hotel.dto.Reserva.ReservaResponse;
import com.proyecto.sistema_hotel.entity.ClienteEntity;
import com.proyecto.sistema_hotel.entity.HabitacionEntity;
import com.proyecto.sistema_hotel.entity.ReservaEntity;
import com.proyecto.sistema_hotel.enums.EstadoReserva;
import com.proyecto.sistema_hotel.mapper.ReservaMapper;

@Service
@Transactional
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final HabitacionRepository habitacionRepository;
    private final ReservaMapper mapper;

    public ReservaService(ReservaRepository reservaRepository,
            ClienteRepository clienteRepository,
            HabitacionRepository habitacionRepository,
            ReservaMapper mapper) {
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.habitacionRepository = habitacionRepository;
        this.mapper = mapper;
    }

    // CREAR RESERVA
    public ReservaResponse crearReserva(CrearReservaRequest request) {

        validarFechas(request.getFechaInicio(), request.getFechaFin());

        ClienteEntity cliente;
        if (request.getIdCliente() != null) {
            cliente = obtenerCliente(request.getIdCliente());
        } else if (request.getDni() != null) {
            // Intentar buscar por DNI o crear uno nuevo
            cliente = clienteRepository.findByDocumento(request.getDni())
                    .orElseGet(() -> {
                        ClienteEntity nuevo = new ClienteEntity();
                        nuevo.setDocumento(request.getDni());

                        // Dividir el nombre completo en nombre y apellido
                        String nombreCompleto = request.getNombre();
                        if (nombreCompleto != null && nombreCompleto.contains(" ")) {
                            int lastSpace = nombreCompleto.lastIndexOf(" ");
                            nuevo.setNombre(nombreCompleto.substring(0, lastSpace));
                            nuevo.setApellido(nombreCompleto.substring(lastSpace + 1));
                        } else {
                            nuevo.setNombre(nombreCompleto);
                            nuevo.setApellido("."); // Valor por defecto si no hay espacio
                        }

                        nuevo.setCorreo(request.getEmail());
                        nuevo.setTelefono(request.getTelefono());
                        return clienteRepository.save(nuevo);
                    });
        } else {
            throw new RuntimeException("Debe proporcionar un idCliente o los datos del cliente (DNI)");
        }

        HabitacionEntity habitacion = obtenerHabitacion(request.getIdHabitacion());

        validarDisponibilidad(
                habitacion.getIdHabitacion(),
                request.getFechaInicio(),
                request.getFechaFin());

        BigDecimal costo = calcularCosto(habitacion, request.getFechaInicio(), request.getFechaFin());

        ReservaEntity reserva = new ReservaEntity();
        reserva.setCliente(cliente);
        reserva.setHabitacion(habitacion);
        reserva.setFechaInicio(request.getFechaInicio());
        reserva.setFechaFin(request.getFechaFin());
        reserva.setCostoTotal(costo);
        reserva.setEstado(EstadoReserva.PENDIENTE);

        return mapper.toResponse(reservaRepository.save(reserva));
    }

    // Reemplazar el método actual por estas dos versiones
    public ReservaResponse crearReservaDesdeChatbot(Long clienteId, LocalDate inicio, LocalDate fin) {
        // Busca la primera disponible y llama al método principal
        List<HabitacionEntity> disponibles = habitacionRepository.buscarDisponibles(inicio, fin);
        if (disponibles.isEmpty())
            throw new RuntimeException("No hay disponibilidad");
        return crearReservaDesdeChatbot(clienteId, inicio, fin, disponibles.get(0).getIdHabitacion());
    }

    public ReservaResponse crearReservaDesdeChatbot(Long clienteId, LocalDate inicio, LocalDate fin,
            Long habitacionId) {
        // 1. Validaciones
        validarFechas(inicio, fin);
        validarDisponibilidad(habitacionId, inicio, fin);

        // 2. Obtención de objetos
        ClienteEntity cliente = obtenerCliente(clienteId);
        HabitacionEntity habitacion = obtenerHabitacion(habitacionId);

        // 3. Cálculo de negocio
        BigDecimal costo = calcularCosto(habitacion, inicio, fin);

        // 4. Persistencia (Consistente con el resto del sistema)
        ReservaEntity reserva = new ReservaEntity();
        reserva.setCliente(cliente);
        reserva.setHabitacion(habitacion);
        reserva.setFechaInicio(inicio);
        reserva.setFechaFin(fin);
        reserva.setCostoTotal(costo);
        reserva.setEstado(EstadoReserva.CONFIRMADA); // Se mantiene la decisión de negocio del chatbot

        return mapper.toResponse(reservaRepository.save(reserva));
    }

    public List<ReservaResponse> obtenerReservasDelCliente() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        ClienteEntity cliente = clienteRepository.findByCorreo(email)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        List<ReservaEntity> reservas = reservaRepository.findByClienteIdCliente(cliente.getIdCliente());

        return reservas.stream()
                .map(mapper::toResponse)
                .toList();
    }

    // MODIFICAR
    public ReservaResponse modificarReserva(Long id, CrearReservaRequest request) {

        validarFechas(request.getFechaInicio(), request.getFechaFin());

        ReservaEntity reserva = obtenerReserva(id);

        validarDisponibilidadModificacion(
                reserva.getHabitacion().getIdHabitacion(),
                id,
                request.getFechaInicio(),
                request.getFechaFin());

        BigDecimal costo = calcularCosto(
                reserva.getHabitacion(),
                request.getFechaInicio(),
                request.getFechaFin());

        reserva.setFechaInicio(request.getFechaInicio());
        reserva.setFechaFin(request.getFechaFin());
        reserva.setCostoTotal(costo);

        return mapper.toResponse(reservaRepository.save(reserva));
    }

    public ReservaResponse asignarHabitacion(Long idReserva, Long idHabitacion) {

        ReservaEntity reserva = reservaRepository.findById(idReserva)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        HabitacionEntity habitacion = obtenerHabitacion(idHabitacion);

        validarDisponibilidad(
                habitacion.getIdHabitacion(),
                reserva.getFechaInicio(),
                reserva.getFechaFin());

        reserva.setHabitacion(habitacion);

        return mapper.toResponse(reservaRepository.save(reserva));
    }

    // ===============================
    // MÉTODOS PARA RECEPCIONISTA
    // ===============================

    // RF45
    public ReservaResponse registrarCheckIn(Long id) {
        ReservaEntity reserva = obtenerReserva(id);
        if (reserva.getEstado() != EstadoReserva.CONFIRMADA && reserva.getEstado() != EstadoReserva.PENDIENTE) {
            throw new RuntimeException("La reserva debe estar confirmada o pendiente para el check-in");
        }
        reserva.setEstado(EstadoReserva.HOSPEDADO);
        // Podríamos marcar la habitación como OCUPADA aquí
        reserva.getHabitacion().setEstado(com.proyecto.sistema_hotel.enums.EstadoHabitacion.OCUPADA);
        return mapper.toResponse(reservaRepository.save(reserva));
    }

    // RF46
    public ReservaResponse registrarCheckOut(Long id) {
        ReservaEntity reserva = obtenerReserva(id);
        if (reserva.getEstado() != EstadoReserva.HOSPEDADO) {
            throw new RuntimeException("Solo se puede hacer check-out de huéspedes hospedados");
        }
        reserva.setEstado(EstadoReserva.COMPLETADA);
        // Marcar habitación como LIMPIEZA o DISPONIBLE (negocio: limpieza)
        reserva.getHabitacion().setEstado(com.proyecto.sistema_hotel.enums.EstadoHabitacion.DISPONIBLE);
        return mapper.toResponse(reservaRepository.save(reserva));
    }

    // RF47
    public List<ReservaResponse> listarReservasHoy() {
        return reservaRepository.findByFechaInicio(LocalDate.now())
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // RF50, RF51
    public List<ReservaResponse> buscarReservas(String cliente, LocalDate inicio, LocalDate fin, String estado) {
        EstadoReserva estadoEnum = (estado != null && !estado.isEmpty()) ? EstadoReserva.valueOf(estado.toUpperCase())
                : null;
        return reservaRepository.buscarConFiltros(cliente, inicio, fin, estadoEnum)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // RF17 (Modificado para recepcionista)
    public ReservaResponse cancelarReserva(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        boolean esRecepcionista = SecurityContextHolder.getContext()
                .getAuthentication()
                .getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_RECEPCIONISTA"));

        ReservaEntity reserva = obtenerReserva(id);

        if (!esRecepcionista && !reserva.getCliente().getCorreo().equals(email)) {
            throw new RuntimeException("No autorizado");
        }

        if (!esRecepcionista && reserva.getEstado().equals(EstadoReserva.CONFIRMADA)) {
            throw new RuntimeException("No se puede cancelar una reserva confirmada");
        }

        reserva.setEstado(EstadoReserva.CANCELADA);

        return mapper.toResponse(reservaRepository.save(reserva));
    }

    // ===============================
    // MÉTODOS PRIVADOS (LIMPIEZA)
    // ===============================

    private void validarFechas(LocalDate inicio, LocalDate fin) {
        if (inicio.isAfter(fin)) {
            throw new RuntimeException("La fecha de inicio debe ser anterior a la fecha de fin");
        }
    }

    private ClienteEntity obtenerCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    private HabitacionEntity obtenerHabitacion(Long id) {
        return habitacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));
    }

    private ReservaEntity obtenerReserva(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    private void validarDisponibilidad(Long habitacionId, LocalDate inicio, LocalDate fin) {

        boolean conflicto = reservaRepository.existeConflictoReserva(
                habitacionId, inicio, fin);

        if (conflicto) {
            throw new RuntimeException("No hay disponibilidad para esas fechas");
        }
    }

    private void validarDisponibilidadModificacion(Long habitacionId, Long reservaId,
            LocalDate inicio, LocalDate fin) {

        boolean conflicto = reservaRepository.existeConflictoReservaModificacion(
                habitacionId, reservaId, inicio, fin);

        if (conflicto) {
            throw new RuntimeException("Conflicto de fechas");
        }
    }

    private BigDecimal calcularCosto(HabitacionEntity habitacion, LocalDate inicio, LocalDate fin) {

        long dias = ChronoUnit.DAYS.between(inicio, fin);

        return habitacion.getPrecio().multiply(BigDecimal.valueOf(dias));
    }
}