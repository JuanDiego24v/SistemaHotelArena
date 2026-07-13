package com.proyecto.sistema_hotel.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import com.proyecto.sistema_hotel.service.CustomUserDetailsService;

import org.springframework.security.authentication.AuthenticationManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Habilitar CORS y deshabilitar CSRF
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();

                    config.setAllowedOrigins(List.of(
                            "http://127.0.0.1:4200",
                            "http://localhost:4200",
                            "http://localhost:5500"));

                    config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
                    config.setAllowedHeaders(List.of("*"));
                    config.setAllowCredentials(true);

                    return config;
                }))
                .csrf(csrf -> csrf.disable())

                // 2. Política sin estado (JWT)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // RECURSOS ESTÁTICOS
                        .requestMatchers(
                                "/", "/index.html", "/rooms.html", "/login.html",
                                "/css/**", "/js/**", "/images/**", "/favicon.ico")
                        .permitAll()

                        // ENDPOINTS PÚBLICOS
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/bot/**").permitAll()
                        .requestMatchers("/api/v1/chatbot/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/habitaciones/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/habitaciones").permitAll()
                        .requestMatchers(HttpMethod.GET, "/tipos-habitacion/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/clientes").permitAll()
                        .requestMatchers(HttpMethod.GET, "/clientes/documento/**").permitAll()
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // ROLES PRIVADOS - ADMIN / RECEPCIONISTA / CLIENTE
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/reportes/**").hasRole("ADMIN")
                        .requestMatchers("/usuarios/**").hasRole("ADMIN")
                        .requestMatchers("/recepcion/**").hasAnyRole("ADMIN", "RECEPCIONISTA")

                        // Operaciones Operativas de Reservas (ADMIN/RECEPCIONISTA)
                        .requestMatchers("/reservas/hoy").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers("/reservas/busqueda").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers("/reservas/{id}/checkin").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers("/reservas/{id}/checkout").hasAnyRole("ADMIN", "RECEPCIONISTA")

                        // Operaciones de Habitaciones
                        .requestMatchers(HttpMethod.POST, "/habitaciones/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/habitaciones/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/habitaciones/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/habitaciones/**").hasAnyRole("ADMIN", "RECEPCIONISTA")

                        // Operaciones de Tipos de Habitación
                        .requestMatchers(HttpMethod.POST, "/tipos-habitacion/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/tipos-habitacion/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/tipos-habitacion/**").hasRole("ADMIN")

                        // Endpoints de cliente propio (antes de las reglas genéricas de clientes)
                        .requestMatchers("/clientes/me").authenticated()

                        // Operaciones de Clientes Privadas (ADMIN/RECEPCIONISTA)
                        .requestMatchers("/clientes/busqueda").hasAnyRole("ADMIN", "RECEPCIONISTA")
                        .requestMatchers("/clientes/**").hasAnyRole("ADMIN", "RECEPCIONISTA")

                        // Endpoints accesibles por cualquier usuario autenticado (incluido CLIENTE)
                        .requestMatchers("/reservas/mis-reservas").authenticated()
                        .requestMatchers(HttpMethod.POST, "/reservas").authenticated()
                        .requestMatchers("/reservas/*/cancelar").authenticated()
                        .requestMatchers("/pagos/mis-pagos").authenticated()
                        .requestMatchers("/pagos/**").authenticated()

                        // Todo lo demás
                        .anyRequest().authenticated())

                // FILTRO JWT
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                // MANEJO DE EXCEPCIONES (Evita redirección 302 a /login)
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setContentType("application/json");
                            response.setStatus(jakarta.servlet.http.HttpServletResponse.SC_UNAUTHORIZED);
                            response.getWriter().write("{\"error\": \"No autorizado\", \"message\": \"" + authException.getMessage() + "\"}");
                        })
                );

        return http.build();
    }

    @Bean
    public org.springframework.security.authentication.dao.DaoAuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {
        org.springframework.security.authentication.dao.DaoAuthenticationProvider authProvider = new org.springframework.security.authentication.dao.DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}