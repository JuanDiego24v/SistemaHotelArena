package com.proyecto.sistema_hotel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.sistema_hotel.dto.CheckInOut.CheckInRequest;
import com.proyecto.sistema_hotel.dto.CheckInOut.CheckOutRequest;
import com.proyecto.sistema_hotel.dto.CheckInOut.CheckInOutResponse;
import com.proyecto.sistema_hotel.entity.CheckInOutEntity;
import com.proyecto.sistema_hotel.entity.ReservaEntity;
import com.proyecto.sistema_hotel.mapper.CheckInOutMapper;
import com.proyecto.sistema_hotel.repository.CheckInOutRepository;
import com.proyecto.sistema_hotel.repository.ReservaRepository;

import com.proyecto.sistema_hotel.enums.EstadoHabitacion;
import com.proyecto.sistema_hotel.enums.EstadoReserva;

import java.time.LocalDateTime;

@Service
@Transactional
public class CheckInOutService {

    private final CheckInOutRepository checkRepository;
    private final ReservaRepository reservaRepository;

    public CheckInOutService(
            CheckInOutRepository checkRepository,
            ReservaRepository reservaRepository) {

        this.checkRepository = checkRepository;
        this.reservaRepository = reservaRepository;
    }

    public CheckInOutResponse registrarCheckIn(
            CheckInRequest request) {

        ReservaEntity reserva = reservaRepository
                .findById(request.getIdReserva())
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        if (reserva.getEstado() != EstadoReserva.CONFIRMADA && reserva.getEstado() != EstadoReserva.PENDIENTE) {
            throw new RuntimeException("La reserva debe estar confirmada o pendiente para el check-in");
        }

        if (checkRepository.existsByReserva_IdReserva(
                reserva.getIdReserva())) {

            throw new RuntimeException(
                    "La reserva ya tiene check-in registrado");
        }

        CheckInOutEntity check = new CheckInOutEntity();

        check.setReserva(reserva);

        check.setFechaCheckIn(LocalDateTime.now());

        check.setObservacionesIngreso(
                request.getObservaciones());

        reserva.setEstado(EstadoReserva.HOSPEDADO);
        if (reserva.getHabitacion() != null) {
            reserva.getHabitacion().setEstado(EstadoHabitacion.OCUPADA);
        }

        reservaRepository.save(reserva);
        checkRepository.save(check);

        return CheckInOutMapper.toResponse(check);
    }

    public CheckInOutResponse registrarCheckOut(
            CheckOutRequest request) {

        CheckInOutEntity check = checkRepository
                .findByReserva_IdReserva(
                        request.getIdReserva())
                .orElseThrow(() -> new RuntimeException(
                        "No existe check-in para la reserva"));

        ReservaEntity reserva = check.getReserva();
        if (reserva.getEstado() != EstadoReserva.HOSPEDADO) {
            throw new RuntimeException("Solo se puede hacer check-out de huéspedes hospedados");
        }

        if (check.getFechaCheckOut() != null) {

            throw new RuntimeException(
                    "La reserva ya tiene check-out registrado");
        }

        check.setFechaCheckOut(LocalDateTime.now());

        check.setObservacionesSalida(
                request.getObservaciones());

        reserva.setEstado(EstadoReserva.COMPLETADA);
        if (reserva.getHabitacion() != null) {
            reserva.getHabitacion().setEstado(EstadoHabitacion.DISPONIBLE);
        }

        reservaRepository.save(reserva);
        checkRepository.save(check);

        return CheckInOutMapper.toResponse(check);
    }

    public CheckInOutResponse obtenerPorReserva(
            Long idReserva) {

        CheckInOutEntity check = checkRepository
                .findByReserva_IdReserva(idReserva)
                .orElseThrow(() -> new RuntimeException(
                        "No existe información de check-in/out"));

        return CheckInOutMapper.toResponse(check);
    }

    public CheckInOutResponse obtenerPorId(
            Long idCheck) {

        CheckInOutEntity check = checkRepository
                .findById(idCheck)
                .orElseThrow(() -> new RuntimeException(
                        "Registro no encontrado"));

        return CheckInOutMapper.toResponse(check);
    }
}
