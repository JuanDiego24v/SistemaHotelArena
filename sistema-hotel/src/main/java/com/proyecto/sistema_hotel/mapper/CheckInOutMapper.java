package com.proyecto.sistema_hotel.mapper;

import com.proyecto.sistema_hotel.dto.CheckInOut.CheckInOutResponse;
import com.proyecto.sistema_hotel.entity.CheckInOutEntity;

public class CheckInOutMapper {

    private CheckInOutMapper() {
    }

    public static CheckInOutResponse toResponse(CheckInOutEntity entity) {

        CheckInOutResponse response = new CheckInOutResponse();

        response.setIdCheck(entity.getIdCheck());

        response.setIdReserva(
                entity.getReserva().getIdReserva());

        response.setFechaCheckIn(
                entity.getFechaCheckIn());

        response.setFechaCheckOut(
                entity.getFechaCheckOut());

        response.setObservacionesIngreso(
                entity.getObservacionesIngreso());

        response.setObservacionesSalida(
                entity.getObservacionesSalida());

        return response;
    }
}
