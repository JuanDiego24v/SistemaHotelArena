package com.proyecto.sistema_hotel.chatbot1;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.proyecto.sistema_hotel.service.HabitacionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.proyecto.sistema_hotel.service.ClienteService;
import com.proyecto.sistema_hotel.service.ReservaService;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.SolicitudServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.service.ServicioService;
import com.proyecto.sistema_hotel.servicios_hotel.service.SolicitudServicioService;

import java.time.LocalDate;

@Component
public class HotelTools {

    private final HabitacionService habitacionService;
    private final ClienteService clienteService;
    private final ReservaService reservaService;
    private final ServicioService servicioService;
    private final SolicitudServicioService solicitudServicioService;

    public HotelTools(HabitacionService habitacionService,
            ClienteService clienteService,
            ReservaService reservaService,
            ServicioService servicioService,
            SolicitudServicioService solicitudServicioService) {
        this.habitacionService = habitacionService;
        this.clienteService = clienteService;
        this.reservaService = reservaService;
        this.servicioService = servicioService;
        this.solicitudServicioService = solicitudServicioService;
    }

    @Tool(description = "Consulta las habitaciones disponibles entre dos fechas. Las fechas deben estar en formato yyyy-MM-dd.")
    public String consultarHabitacionesDisponibles(String fechaInicio, String fechaFin) {
        try {
            var habitaciones = habitacionService.obtenerDisponibles(fechaInicio, fechaFin);
            if (habitaciones.isEmpty())
                return "No hay habitaciones disponibles para esas fechas.";
            StringBuilder sb = new StringBuilder("Habitaciones disponibles:\n");
            habitaciones.forEach(h -> sb.append(String.format(
                    "- ID: %d | Número: %s | Precio: S/%.2f por noche | Tipo: %s\n",
                    h.getId(), h.getNumero(), h.getPrecio(), h.getTipoHabitacionNombre())));
            return sb.toString();
        } catch (Exception e) {
            return "Error al consultar habitaciones: " + e.getMessage();
        }
    }

    @Tool(description = "Busca un cliente por su número de documento de identidad (DNI o pasaporte).")
    public String buscarClientePorDocumento(String documento) {
        try {
            var cliente = clienteService.obtenerPorDocumento(documento);
            if (cliente == null)
                return "Cliente no encontrado con documento: " + documento;
            return String.format("Cliente encontrado - ID: %d | Nombre: %s %s | Correo: %s",
                    cliente.getId(), cliente.getNombre(), cliente.getApellido(), cliente.getCorreo());
        } catch (Exception e) {
            return "Error al buscar cliente: " + e.getMessage();
        }
    }

    @Tool(description = "Crea una reserva para un cliente. Requiere el ID del cliente, ID de la habitación, fecha de inicio y fecha de fin en formato yyyy-MM-dd.")
    public String crearReserva(Long idCliente, Long idHabitacion, String fechaInicio, String fechaFin) {
        try {
            var reserva = reservaService.crearReservaDesdeChatbot(
                    idCliente,
                    LocalDate.parse(fechaInicio),
                    LocalDate.parse(fechaFin),
                    idHabitacion);
            return String.format(
                    "✅ Reserva creada exitosamente:\n" +
                            "- ID Reserva: %d\n" +
                            "- ID Habitación: %d\n" +
                            "- Fecha inicio: %s\n" +
                            "- Fecha fin: %s\n" +
                            "- Costo total: S/%.2f\n" +
                            "- Estado: %s",
                    reserva.getIdReserva(),
                    reserva.getIdHabitacion(),
                    reserva.getFechaInicio(),
                    reserva.getFechaFin(),
                    reserva.getCostoTotal(),
                    reserva.getEstado());
        } catch (Exception e) {
            return "Error al crear la reserva: " + e.getMessage();
        }
    }

    @Tool(description = """
            Obtiene la URL de navegación para una sección del sistema. DEBES llamar a
            esta función para obtener el enlace correcto antes de responder al usuario.
            Secciones disponibles: 'inicio', 'habitaciones', 'servicios', 'login',
            'perfil', 'reservas', 'pagos', 'mis servicios'.
            """)
    public String redirigirA(String seccion) {
        return switch (seccion.toLowerCase().trim()) {
            case "inicio" -> "REDIRECT:/";
            case "habitaciones" -> "REDIRECT:/rooms";
            case "servicios" -> "REDIRECT:/servicios";
            case "login" -> "REDIRECT:/login";
            case "perfil" -> "REDIRECT:/panelusuario/perfil";
            case "reservas" -> "REDIRECT:/panelusuario/reservas";
            case "pagos" -> "REDIRECT:/panelusuario/pagos";
            case "mis servicios" -> "REDIRECT:/panelusuario/servicios";
            default -> "REDIRECT:/";
        };
    }

    // Servicios del hotel

    @Tool(description = """
            Lista todos los servicios disponibles del hotel con sus IDs, nombres y precios.
            Llama a esta función cuando el cliente quiera solicitar un servicio o
            preguntar qué servicios ofrece el hotel.
            """)
    public String listarServiciosDisponibles() {
        try {
            var servicios = servicioService.listarServicios()
                    .stream()
                    .filter(s -> s.getDisponible())
                    .toList();
            if (servicios.isEmpty())
                return "No hay servicios disponibles en este momento.";
            StringBuilder sb = new StringBuilder("Servicios disponibles:\n");
            servicios.forEach(s -> sb.append(String.format(
                    "- ID: %d | %s | %s | Precio: %s\n",
                    s.getIdServicio(),
                    s.getNombre(),
                    s.getCategoria(),
                    s.getPrecio() != null ? "S/." + s.getPrecio() : "Consultar")));
            return sb.toString();
        } catch (Exception e) {
            return "Error al listar servicios: " + e.getMessage();
        }
    }

    @Tool(description = """
            Crea una solicitud de servicio para un cliente.
            Requiere:
            - idServicio: ID del servicio elegido
            - idReserva: ID de la reserva del cliente (el cliente debe proporcionarlo)
            - tipoServicio: tipo en mayúsculas (AEROPUERTO, BAR, DESAYUNO, ESTACIONAMIENTO,
              EVENTO, GIMNASIO, LAVANDERIA, LIMPIEZA, PISCINA, PLANCHADO, RESTAURANTE,
              ROOM_SERVICE, SPA, TAXI)
            - observaciones: notas adicionales del cliente (opcional)
            - detalleJson: JSON con los campos específicos del servicio según su tipo:
                * AEROPUERTO: {"tipoServicio":"AEROPUERTO","fecha":"yyyy-MM-dd","hora":"HH:mm","tipoTraslado":"...","aeropuerto":"...","cantidadPersonas":1,"cantidadEquipaje":"..."}
                * BAR: {"tipoServicio":"BAR","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPersonas":1}
                * DESAYUNO: {"tipoServicio":"DESAYUNO","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPersonas":1}
                * ESTACIONAMIENTO: {"tipoServicio":"ESTACIONAMIENTO","fechaInicio":"yyyy-MM-dd","fechaFin":"yyyy-MM-dd","tipoVehiculo":"...","placaVehiculo":"..."}
                * EVENTO: {"tipoServicio":"EVENTO","evento":"...","fecha":"yyyy-MM-dd","cantidadPersonas":1}
                * GIMNASIO: {"tipoServicio":"GIMNASIO","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPersonas":1}
                * LAVANDERIA: {"tipoServicio":"LAVANDERIA","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPrendas":1,"tipoRopa":"..."}
                * LIMPIEZA: {"tipoServicio":"LIMPIEZA","fecha":"yyyy-MM-dd","hora":"HH:mm","tipoLimpieza":"..."}
                * PISCINA: {"tipoServicio":"PISCINA","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPersonas":1}
                * PLANCHADO: {"tipoServicio":"PLANCHADO","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPrendas":1}
                * RESTAURANTE: {"tipoServicio":"RESTAURANTE","fecha":"yyyy-MM-dd","hora":"HH:mm","cantidadPersonas":1}
                * ROOM_SERVICE: {"tipoServicio":"ROOM_SERVICE","fecha":"yyyy-MM-dd","hora":"HH:mm","productos":"...","cantidad":1}
                * SPA: {"tipoServicio":"SPA","fecha":"yyyy-MM-dd","hora":"HH:mm","tipoServicio":"...","cantidadPersonas":1}
                * TAXI: {"tipoServicio":"TAXI","fecha":"yyyy-MM-dd","hora":"HH:mm","destino":"...","cantidadPersonas":1}
            Recopila todos los campos necesarios antes de llamar esta función.
            """)
    public String crearSolicitudServicio(Long idServicio, Long idReserva,
            String tipoServicio, String observaciones,
            String detalleJson) {
        try {
            // Construye el request como JSON y llama al endpoint
            String requestJson = String.format("""
                    {
                        "idServicio": %d,
                        "idReserva": %d,
                        "observaciones": "%s",
                        "detalle": %s
                    }
                    """, idServicio, idReserva,
                    observaciones != null ? observaciones : "",
                    detalleJson);

            // Llama al servicio directamente
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            SolicitudServicioRequest request = mapper.readValue(requestJson, SolicitudServicioRequest.class);
            var response = solicitudServicioService.crearSolicitud(request);

            return String.format(
                    "✅ Solicitud creada exitosamente:\n" +
                            "- ID Solicitud: %d\n" +
                            "- Servicio: %s\n" +
                            "- Estado: %s\n" +
                            "- Fecha: %s",
                    response.getIdSolicitud(),
                    response.getServicio().getNombre(),
                    response.getEstado(),
                    response.getFechaSolicitud());
        } catch (Exception e) {
            return "Error al crear la solicitud: " + e.getMessage();
        }
    }
}