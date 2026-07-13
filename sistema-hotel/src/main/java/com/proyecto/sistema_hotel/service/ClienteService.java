package com.proyecto.sistema_hotel.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.proyecto.sistema_hotel.dto.Cliente.CrearClienteRequest;
import com.proyecto.sistema_hotel.dto.Reserva.ReservaResponse;
import com.proyecto.sistema_hotel.dto.Cliente.ClienteResponse;
import com.proyecto.sistema_hotel.entity.ClienteEntity;
import com.proyecto.sistema_hotel.mapper.ClienteMapper;
import com.proyecto.sistema_hotel.mapper.ReservaMapper;
import com.proyecto.sistema_hotel.repository.ClienteRepository;
import com.proyecto.sistema_hotel.repository.UsuarioRepository;
import com.proyecto.sistema_hotel.entity.UsuarioEntity;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;
    private final ReservaMapper reservaMapper;
    private final UsuarioRepository usuarioRepository;

    public ClienteService(ClienteRepository repository, ClienteMapper mapper, ReservaMapper reservaMapper,
            UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.reservaMapper = reservaMapper;
        this.usuarioRepository = usuarioRepository;
    }

    public ClienteResponse crear(CrearClienteRequest request) {

        if (repository.findByCorreo(request.getCorreo()).isPresent()) {
            throw new RuntimeException("Correo ya registrado");
        }

        ClienteEntity entity = mapper.toEntity(request);

        return mapper.toResponse(repository.save(entity));
    }

    public List<ClienteResponse> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ClienteResponse obtener(Long id) {
        ClienteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return mapper.toResponse(entity);
    }

    public ClienteResponse actualizar(Long id, CrearClienteRequest request) {

        ClienteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        entity.setNombre(request.getNombre());
        entity.setApellido(request.getApellido());
        entity.setCorreo(request.getCorreo());

        return mapper.toResponse(repository.save(entity));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public ClienteEntity obtenerPorCorreo(String correo) {
        return repository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public ClienteResponse obtenerPorDocumento(String documento) {
        return repository.findByDocumento(documento)
                .map(mapper::toResponse)
                .orElse(null);
    }

    public ClienteEntity obtenerOCrearCliente(String email) {
        return repository.findByCorreo(email)
                .orElseGet(() -> {
                    UsuarioEntity usuario = usuarioRepository.findByEmail(email)
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con correo: " + email));

                    ClienteEntity nuevo = new ClienteEntity();
                    nuevo.setCorreo(email);

                    // Dividir el nombre completo si es posible
                    String fullName = usuario.getNombre();
                    if (fullName != null && fullName.contains(" ")) {
                        int lastSpace = fullName.lastIndexOf(" ");
                        nuevo.setNombre(fullName.substring(0, lastSpace));
                        nuevo.setApellido(fullName.substring(lastSpace + 1));
                    } else {
                        nuevo.setNombre(fullName != null ? fullName : "Usuario");
                        nuevo.setApellido(".");
                    }
                    nuevo.setTelefono("");
                    nuevo.setDocumento(null);

                    return repository.save(nuevo);
                });
    }

    public ClienteResponse obtenerClienteAutenticado() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        ClienteEntity cliente = obtenerOCrearCliente(email);

        return mapper.toResponse(cliente);
    }

    public ClienteResponse actualizarClienteAutenticado(CrearClienteRequest request) {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        ClienteEntity cliente = obtenerOCrearCliente(email);

        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setCorreo(request.getCorreo());
        if (request.getTelefono() != null) {
            cliente.setTelefono(request.getTelefono());
        }
        if (request.getDocumento() != null) {
            cliente.setDocumento(request.getDocumento());
        }

        return mapper.toResponse(repository.save(cliente));
    }

    // RF52
    public List<ClienteResponse> buscar(String query) {
        return repository.buscarClientes(query)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // RF53
    public List<ReservaResponse> obtenerHistorialReservas(Long idCliente) {
        ClienteEntity cliente = repository.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return cliente.getReservas()
                .stream()
                .map(reservaMapper::toResponse)
                .toList();
    }
}