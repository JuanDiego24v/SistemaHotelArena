package com.proyecto.sistema_hotel.servicios_hotel.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.entity.ClienteEntity;
import com.proyecto.sistema_hotel.entity.ReservaEntity;
import com.proyecto.sistema_hotel.repository.ClienteRepository;
import com.proyecto.sistema_hotel.repository.ReservaRepository;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.DetalleSolicitudRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudAeropuertoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudBarRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudDesayunoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudEstacionamientoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudEventoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudGimnasioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudLavanderiaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudLimpiezaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudPiscinaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudPlanchadoRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudRestauranteRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudRoomServiceRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudSpaRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudTaxiRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.SolicitudServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ConfiguracionServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.enums.EstadoSolicitudServicio;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.SolicitudServicioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.repository.ConfiguracionServicioRepository;
import com.proyecto.sistema_hotel.servicios_hotel.repository.ServicioRepository;
import com.proyecto.sistema_hotel.servicios_hotel.repository.SolicitudServicioRepository;

@Service
@Transactional
public class SolicitudServicioService {

        private final SolicitudServicioRepository solicitudRepository;
        private final ServicioRepository servicioRepository;
        private final ReservaRepository reservaRepository;
        private final ConfiguracionServicioRepository configuracionRepository;
        private final SolicitudServicioMapper mapper;
        private final ClienteRepository clienteRepository;
        private final Map<String, ProcesadorDetalleSolicitud> procesadores;

        public SolicitudServicioService(
                        SolicitudServicioRepository solicitudRepository,
                        ServicioRepository servicioRepository,
                        ReservaRepository reservaRepository,
                        ConfiguracionServicioRepository configuracionRepository,
                        SolicitudServicioMapper mapper,
                        ClienteRepository clienteRepository,
                        List<ProcesadorDetalleSolicitud> listaProcesadores) {

                this.solicitudRepository = solicitudRepository;
                this.servicioRepository = servicioRepository;
                this.reservaRepository = reservaRepository;
                this.configuracionRepository = configuracionRepository;
                this.mapper = mapper;
                this.clienteRepository = clienteRepository;
                this.procesadores = listaProcesadores.stream()
                                .collect(java.util.stream.Collectors.toMap(ProcesadorDetalleSolicitud::getTipoServicio,
                                                p -> p));
        }

        // RF40 - RF44
        // CREAR SOLICITUD BASE DE SERVICIO
        public SolicitudServicioResponse crearSolicitud(SolicitudServicioRequest request) {

                validarRequest(request);

                ServicioEntity servicio = obtenerServicio(request.getIdServicio());
                validarServicioDisponible(servicio);

                ReservaEntity reserva = obtenerReserva(request.getIdReserva());

                // 1. Obtener fecha/hora del servicio desde el detalle
                LocalDateTime fechaHoraServicio = obtenerFechaHoraServicio(request.getDetalle());

                // 2. Validar tiempo ANTES de persistir
                validarTiempoSolicitud(servicio, fechaHoraServicio);

                // 3. Crear entidad base
                SolicitudServicioEntity solicitud = mapper.toEntity(request);

                // 4. IMPORTANTE: asignar fecha real del servicio (no el mapper)
                solicitud.setFechaSolicitud(fechaHoraServicio);

                solicitud.setServicio(servicio);
                solicitud.setReserva(reserva);
                solicitud.setEstado(EstadoSolicitudServicio.PENDIENTE);
                solicitud.setCostoTotal(servicio.getPrecio());

                SolicitudServicioEntity guardada = solicitudRepository.save(solicitud);

                // 5. Procesar detalle (Strategy)
                if (request.getDetalle() != null) {
                        ProcesadorDetalleSolicitud procesador = procesadorPorTipo(request.getDetalle());

                        procesador.procesarCreacion(request.getDetalle(), guardada);
                }

                // 6. Response
                SolicitudServicioResponse response = mapper.toResponse(guardada);

                if (request.getDetalle() != null) {
                        ProcesadorDetalleSolicitud procesador = procesadorPorTipo(request.getDetalle());

                        response.setDetalle(procesador.obtenerDetalle(guardada));
                }

                return response;
        }

        // RF45
        // INFORMACIÓN WIFI
        @Transactional(readOnly = true)
        public Map<String, String> obtenerInformacionWifi() {

                return Map.of(
                                "red", "HOTEL_WIFI",
                                "password", "Hotel2026",
                                "horario", "24 horas",
                                "condiciones",
                                "Uso exclusivo para huéspedes");
        }

        // RF46
        // CONSULTAR ESTADO SOLICITUD
        @Transactional(readOnly = true)
        public EstadoSolicitudServicio consultarEstado(
                        Long idSolicitud) {

                SolicitudServicioEntity solicitud = obtenerSolicitud(idSolicitud);

                return solicitud.getEstado();
        }

        // RF46
        // LISTAR SOLICITUDES CLIENTE
        @Transactional(readOnly = true)
        public List<SolicitudServicioResponse> listarSolicitudesCliente(Long idCliente) {

                return solicitudRepository
                                .findByReservaClienteIdCliente(idCliente)
                                .stream()
                                .map(mapper::toResponse)
                                .toList();
        }

        // RF47
        // CANCELAR SOLICITUD
        public SolicitudServicioResponse cancelarSolicitud(
                        Long idSolicitud) {

                SolicitudServicioEntity solicitud = obtenerSolicitud(idSolicitud);

                if (solicitud.getEstado() != EstadoSolicitudServicio.PENDIENTE) {

                        throw new RuntimeException("Solo se pueden cancelar solicitudes pendientes");
                }

                solicitud.setEstado(EstadoSolicitudServicio.CANCELADA);

                SolicitudServicioEntity actualizada = solicitudRepository.save(solicitud);

                return mapper.toResponse(actualizada);
        }

        // RF48
        // VALIDAR TIEMPO MÍNIMO
        // RF49
        // VALIDAR TIEMPO MÁXIMO
        private void validarTiempoSolicitud(
                        ServicioEntity servicio,
                        LocalDateTime fechaHoraServicio) {

                ConfiguracionServicioEntity configuracion = servicio.getConfiguracion();

                if (configuracion == null) {
                        throw new RuntimeException("El servicio no tiene configuración");
                }

                // Compute the difference in minutes between now and the requested service time
                long minutosDiferencia = ChronoUnit.MINUTES.between(LocalDateTime.now(), fechaHoraServicio);

                // If the requested time is in the past, reject immediately
                if (minutosDiferencia < 0) {
                        throw new RuntimeException("La fecha de solicitud está en el pasado");
                }

                Integer minutosMinimos = configuracion.getMinutosMinimos();
                Integer minutosMaximos = configuracion.getMinutosMaximos();

                // Minimum time validation (if configured)
                if (minutosMinimos != null && minutosDiferencia < minutosMinimos) {
                        throw new RuntimeException("La solicitud no cumple el tiempo mínimo requerido");
                }

                // Maximum time validation (if configured and greater than 0)
                if (minutosMaximos != null && minutosMaximos > 0 && minutosDiferencia > minutosMaximos) {
                        throw new RuntimeException("La solicitud excede el tiempo máximo permitido");
                }
        }

        // RF49
        // EXPIRAR SOLICITUDES AUTOMÁTICAMENTE
        public void expirarSolicitudes() {

                List<SolicitudServicioEntity> pendientes = solicitudRepository
                                .findByEstado(
                                                EstadoSolicitudServicio.PENDIENTE);

                LocalDateTime ahora = LocalDateTime.now();

                for (SolicitudServicioEntity solicitud : pendientes) {

                        ConfiguracionServicioEntity configuracion = configuracionRepository.findById(
                                        solicitud.getServicio()
                                                        .getIdServicio())
                                        .orElse(null);

                        if (configuracion == null) {
                                continue;
                        }

                        LocalDateTime fechaLimite = solicitud.getFechaSolicitud()
                                        .plusMinutes(
                                                        configuracion
                                                                        .getMinutosMaximos());

                        if (ahora.isAfter(fechaLimite)) {

                                solicitud.setEstado(
                                                EstadoSolicitudServicio.EXPIRADA);

                                solicitudRepository.save(solicitud);
                        }
                }
        }

        // MÉTODOS PRIVADOS

        private SolicitudServicioEntity obtenerSolicitud(
                        Long idSolicitud) {

                return solicitudRepository.findById(idSolicitud)
                                .orElseThrow(() -> new RuntimeException(
                                                "Solicitud no encontrada"));
        }

        private ServicioEntity obtenerServicio(
                        Long idServicio) {

                return servicioRepository.findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Servicio no encontrado"));
        }

        private ReservaEntity obtenerReserva(
                        Long idReserva) {

                return reservaRepository.findById(idReserva)
                                .orElseThrow(() -> new RuntimeException(
                                                "Reserva no encontrada"));
        }

        private void validarServicioDisponible(ServicioEntity servicio) {

                if (!servicio.getDisponible()) {

                        throw new RuntimeException(
                                        "El servicio no está disponible");
                }
        }

        private void validarRequest(
                        SolicitudServicioRequest request) {

                if (request.getIdServicio() == null) {
                        throw new RuntimeException(
                                        "El ID del servicio es obligatorio");
                }

                if (request.getIdReserva() == null) {
                        throw new RuntimeException(
                                        "El ID de la reserva es obligatorio");
                }
        }

        private LocalDateTime obtenerFechaHoraServicio(DetalleSolicitudRequest detalle) {

                if (detalle == null) {
                        throw new RuntimeException("El detalle es obligatorio para calcular la fecha del servicio");
                }

                if (detalle instanceof SolicitudRestauranteRequest r) {
                        return LocalDateTime.of(r.getFecha(), r.getHora());
                }

                if (detalle instanceof SolicitudAeropuertoRequest a) {
                        return LocalDateTime.of(a.getFecha(), a.getHora());
                }

                if (detalle instanceof SolicitudDesayunoRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudBarRequest s) {
                        return LocalDateTime.of(s.getFecha(), s.getHora());
                }

                /*
                 * if (detalle instanceof SolicitudEstacionamientoRequest e) {
                 * return LocalDateTime.of(e.getFecha(), e.getHora());
                 * }
                 */

                /*
                 * if (detalle instanceof SolicitudEventoRequest e) {
                 * return LocalDateTime.of(e.getFecha(), e.getHora());
                 * }
                 */

                if (detalle instanceof SolicitudGimnasioRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudLavanderiaRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudLimpiezaRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudPiscinaRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudPlanchadoRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudRoomServiceRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudSpaRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                if (detalle instanceof SolicitudTaxiRequest d) {
                        return LocalDateTime.of(d.getFecha(), d.getHora());
                }

                throw new RuntimeException("Tipo de detalle no soportado: " +
                                detalle.getClass().getSimpleName());
        }

        private ProcesadorDetalleSolicitud procesadorPorTipo(DetalleSolicitudRequest detalle) {

                String tipo = detalle.getClass().getSimpleName();
                String tipoLimpio = tipo.replace("Solicitud", "")
                                .replace("Request", "")
                                .toUpperCase();

                if ("ROOMSERVICE".equals(tipoLimpio)) {
                        tipoLimpio = "ROOM_SERVICE";
                }

                ProcesadorDetalleSolicitud procesador = procesadores.get(tipoLimpio);

                if (procesador == null) {
                        throw new RuntimeException("No hay procesador para el servicio: " + tipoLimpio);
                }

                return procesador;
        }

        // BRIDGING METHODS FOR SOLICITUD_SERVICIO_CONTROLLER
        @Transactional(readOnly = true)
        public List<SolicitudServicioResponse> obtenerSolicitudesDelCliente() {
                String email = SecurityContextHolder.getContext()
                                .getAuthentication()
                                .getName();

                ClienteEntity cliente = clienteRepository.findByCorreo(email)
                                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

                return listarSolicitudesCliente(cliente.getIdCliente());
        }

        @Transactional(readOnly = true)
        public SolicitudServicioResponse obtenerSolicitudPorId(Long idSolicitud) {
                SolicitudServicioEntity entidad = obtenerSolicitud(idSolicitud);
                SolicitudServicioResponse response = mapper.toResponse(entidad);

                String tipoLimpio = entidad.getServicio().getCategoria().getNombre().toUpperCase().replace(" ", "_"); // Assuming
                                                                                                                      // category
                                                                                                                      // maps
                                                                                                                      // to
                                                                                                                      // type,
                                                                                                                      // or
                                                                                                                      // we
                                                                                                                      // can
                                                                                                                      // iterate
                                                                                                                      // processors
                                                                                                                      // until
                                                                                                                      // one
                                                                                                                      // finds
                                                                                                                      // detail.
                // A better approach since we don't store "tipo" directly on the base entity
                // except via Servicio, is to try all processors and get the first non-null
                // detail:
                for (ProcesadorDetalleSolicitud proc : procesadores.values()) {
                        com.proyecto.sistema_hotel.servicios_hotel.dto.Response.DetalleSolicitudResponse det = proc
                                        .obtenerDetalle(entidad);
                        if (det != null) {
                                response.setDetalle(det);
                                break;
                        }
                }

                return response;
        }

        @Transactional(readOnly = true)
        public List<SolicitudServicioResponse> obtenerSolicitudesPendientes() {
                return solicitudRepository.findByEstado(EstadoSolicitudServicio.PENDIENTE)
                                .stream()
                                .map(mapper::toResponse)
                                .toList();
        }

        public SolicitudServicioResponse aceptarSolicitud(Long idSolicitud) {
                SolicitudServicioEntity solicitud = obtenerSolicitud(idSolicitud);
                solicitud.setEstado(EstadoSolicitudServicio.ACEPTADA);
                return mapper.toResponse(solicitudRepository.save(solicitud));
        }

        public SolicitudServicioResponse rechazarSolicitud(Long idSolicitud) {
                SolicitudServicioEntity solicitud = obtenerSolicitud(idSolicitud);
                solicitud.setEstado(EstadoSolicitudServicio.RECHAZADA);
                return mapper.toResponse(solicitudRepository.save(solicitud));
        }

        public SolicitudServicioResponse actualizarEstado(Long idSolicitud, EstadoSolicitudServicio estado) {
                SolicitudServicioEntity solicitud = obtenerSolicitud(idSolicitud);
                solicitud.setEstado(estado);
                return mapper.toResponse(solicitudRepository.save(solicitud));
        }

        public void cancelarSolicitudesExpiradas() {
                expirarSolicitudes();
        }

        @Transactional(readOnly = true)
        public Boolean validarTiempoSolicitud(Long idSolicitud) {
                try {
                        SolicitudServicioEntity solicitud = obtenerSolicitud(idSolicitud);
                        validarTiempoSolicitud(solicitud.getServicio(), solicitud.getFechaSolicitud());
                        return true;
                } catch (Exception e) {
                        return false;
                }
        }
}