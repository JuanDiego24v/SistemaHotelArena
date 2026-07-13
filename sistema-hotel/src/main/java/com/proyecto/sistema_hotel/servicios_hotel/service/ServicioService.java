package com.proyecto.sistema_hotel.servicios_hotel.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.ServicioRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ConfiguracionServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.ServicioResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.CategoriaServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ConfiguracionServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.entity.ServicioEntity;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.CategoriaServicioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.ConfiguracionServicioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.mapper.ServicioMapper;
import com.proyecto.sistema_hotel.servicios_hotel.repository.CategoriaServicioRepository;
import com.proyecto.sistema_hotel.servicios_hotel.repository.ConfiguracionServicioRepository;
import com.proyecto.sistema_hotel.servicios_hotel.repository.ServicioRepository;

@Service
@Transactional
public class ServicioService {

        private final ServicioRepository servicioRepository;
        private final CategoriaServicioRepository categoriaRepository;
        private final ConfiguracionServicioRepository configuracionRepository;

        private final ServicioMapper servicioMapper;
        private final CategoriaServicioMapper categoriaMapper;
        private final ConfiguracionServicioMapper configuracionMapper;

        public ServicioService(
                        ServicioRepository servicioRepository,
                        CategoriaServicioRepository categoriaRepository,
                        ConfiguracionServicioRepository configuracionRepository,
                        ServicioMapper servicioMapper,
                        CategoriaServicioMapper categoriaMapper,
                        ConfiguracionServicioMapper configuracionMapper) {

                this.servicioRepository = servicioRepository;
                this.categoriaRepository = categoriaRepository;
                this.configuracionRepository = configuracionRepository;

                this.servicioMapper = servicioMapper;
                this.categoriaMapper = categoriaMapper;
                this.configuracionMapper = configuracionMapper;
        }

        // RF37 VISUALIZAR SERVICIOS DISPONIBLES
        @Transactional(readOnly = true)
        public List<ServicioResponse> listarServiciosDisponibles() {

                return servicioRepository
                                .findByDisponibleTrue()
                                .stream()
                                .map(servicioMapper::toResponse)
                                .toList();
        }

        // RF38 CONSULTAR DETALLE DE SERVICIO
        @Transactional(readOnly = true)
        public ServicioResponse obtenerDetalleServicio(@NonNull Long idServicio) {

                ServicioEntity servicio = servicioRepository
                                .findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Servicio no encontrado"));

                return servicioMapper.toResponse(servicio);
        }

        // RF39 CONSULTAR CONFIGURACIÓN DE TIEMPOS
        @Transactional(readOnly = true)
        public ConfiguracionServicioResponse obtenerConfiguracion(
                        @NonNull Long idServicio) {

                ConfiguracionServicioEntity configuracion = configuracionRepository
                                .findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Configuración no encontrada"));

                return configuracionMapper.toResponse(configuracion);
        }

        // ADMIN - CREAR SERVICIO RF62
        public ServicioResponse crearServicio(
                        ServicioRequest request) {

                CategoriaServicioEntity categoria = categoriaRepository
                                .findById(request.getIdCategoria())
                                .orElseThrow(() -> new RuntimeException(
                                                "Categoría no encontrada"));

                ServicioEntity servicio = servicioMapper.toEntity(request);

                servicio.setCategoria(categoria);

                ServicioEntity guardado = servicioRepository.save(servicio);

                return servicioMapper.toResponse(guardado);
        }

        // ADMIN - EDITAR SERVICIO RF63
        public ServicioResponse actualizarServicio(
                        @NonNull Long idServicio,
                        ServicioRequest request) {

                ServicioEntity servicio = servicioRepository
                                .findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Servicio no encontrado"));

                CategoriaServicioEntity categoria = categoriaRepository
                                .findById(request.getIdCategoria())
                                .orElseThrow(() -> new RuntimeException(
                                                "Categoría no encontrada"));

                servicio.setNombre(request.getNombre());
                servicio.setDescripcion(request.getDescripcion());
                servicio.setPrecio(request.getPrecio());
                servicio.setDisponible(request.getDisponible());
                servicio.setRequiereProgramacion(
                                request.getRequiereProgramacion());

                servicio.setCategoria(categoria);

                ServicioEntity actualizado = servicioRepository.save(servicio);

                return servicioMapper.toResponse(actualizado);
        }

        // ADMIN - DESACTIVAR SERVICIO RF64
        public ServicioResponse desactivarServicio(
                        @NonNull Long idServicio) {

                ServicioEntity servicio = servicioRepository
                                .findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Servicio no encontrado"));

                servicio.setDisponible(false);

                ServicioEntity actualizado = servicioRepository.save(servicio);

                return servicioMapper.toResponse(actualizado);
        }

        // ADMIN - ACTIVAR SERVICIO
        public ServicioResponse activarServicio(
                        @NonNull Long idServicio) {

                ServicioEntity servicio = servicioRepository
                                .findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Servicio no encontrado"));

                servicio.setDisponible(true);

                ServicioEntity actualizado = servicioRepository.save(servicio);

                return servicioMapper.toResponse(actualizado);
        }

        // RF65 DEFINIR SI SERVICIO ES GRATUITO O DE PAGO
        public ServicioResponse actualizarPrecio(
                        @NonNull Long idServicio,
                        BigDecimal precio) {

                ServicioEntity servicio = servicioRepository
                                .findById(idServicio)
                                .orElseThrow(() -> new RuntimeException(
                                                "Servicio no encontrado"));

                servicio.setPrecio(precio);

                ServicioEntity actualizado = servicioRepository.save(servicio);

                return servicioMapper.toResponse(actualizado);
        }

        // EXTRA LISTAR SERVICIOS POR CATEGORÍA
        @Transactional(readOnly = true)
        public List<ServicioResponse> listarPorCategoria(
                        Long idCategoria) {

                return servicioRepository
                                .findByCategoriaIdCategoria(idCategoria)
                                .stream()
                                .map(servicioMapper::toResponse)
                                .toList();
        }

        // BRIDGING METHODS FOR SERVICIO_CONTROLLER (USER CUSTOMIZATIONS)
        @Transactional(readOnly = true)
        public List<ServicioResponse> listarServicios() {
                return servicioRepository.findAll()
                                .stream()
                                .map(servicioMapper::toResponse)
                                .toList();
        }

        @Transactional(readOnly = true)
        public ServicioResponse obtenerServicioPorId(@NonNull Long idServicio) {
                return obtenerDetalleServicio(idServicio);
        }

        @Transactional(readOnly = true)
        public ConfiguracionServicioResponse obtenerConfiguracionServicio(@NonNull Long idServicio) {
                return obtenerConfiguracion(idServicio);
        }

        @Transactional(readOnly = true)
        public String obtenerInformacionWifi() {
                return "Red: ArenaHotel_WiFi | Clave: ArenaGuest2026!";
        }

        public ServicioResponse registrarServicio(ServicioRequest request) {
                return crearServicio(request);
        }

        public ServicioResponse convertirServicioAGratuito(@NonNull Long idServicio) {
                return actualizarPrecio(idServicio, BigDecimal.ZERO);
        }

        public ServicioResponse convertirServicioAPago(@NonNull Long idServicio, @NonNull Double precio) {
                return actualizarPrecio(idServicio, BigDecimal.valueOf(precio));
        }

        public void eliminarServicio(@NonNull Long idServicio) {
                ServicioEntity servicio = servicioRepository.findById(idServicio)
                                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
                servicioRepository.delete(servicio);
        }
}
