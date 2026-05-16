package com.proyecto.sistema_hotel.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.proyecto.sistema_hotel.dto.Login.LoginRequest;
import com.proyecto.sistema_hotel.dto.Login.LoginResponse;
import com.proyecto.sistema_hotel.dto.Usuario.UsuarioRequest;
import com.proyecto.sistema_hotel.dto.Usuario.UsuarioResponse;
import com.proyecto.sistema_hotel.entity.UsuarioEntity;
import com.proyecto.sistema_hotel.security.JwtProvider;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtProvider jwtProvider;
    private final com.proyecto.sistema_hotel.service.UsuarioService usuarioService;

    public AuthController(AuthenticationManager authManager,
            JwtProvider jwtProvider,
            com.proyecto.sistema_hotel.service.UsuarioService usuarioService) {
        this.authManager = authManager;
        this.jwtProvider = jwtProvider;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        System.out.println(">>> Intentando login para: " + request.getEmail());
        try {
            // 1. Autenticación con Spring Security
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()));

            // 2. Generar el Token
            String token = jwtProvider.generarToken(request.getEmail());

            // 3. Obtener los datos del usuario
            UsuarioResponse usuarioDto = usuarioService.obtenerPorEmail(request.getEmail());

            // 4. Construir respuesta
            LoginResponse response = new LoginResponse();
            response.setToken(token);
            response.setEmail(request.getEmail());
            response.setRol(usuarioDto.getRol());
            response.setNombre(usuarioDto.getNombre());

            return ResponseEntity.ok(response);
        } catch (org.springframework.security.core.AuthenticationException e) {
            System.out.println("[ERROR LOGIN]: Credenciales inválidas para " + request.getEmail());
            return ResponseEntity.status(401).body(java.util.Map.of("error", "Credenciales inválidas"));
        } catch (Exception e) {
            System.out.println("[ERROR LOGIN]: Error inesperado: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).body(java.util.Map.of("error", "Error interno del servidor"));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UsuarioRequest request) {
        usuarioService.registrar(request);
        return ResponseEntity.ok(java.util.Map.of("message", "Usuario registrado exitosamente"));
    }
}