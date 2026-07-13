package com.proyecto.sistema_hotel.servicios_hotel.service;

import com.proyecto.sistema_hotel.servicios_hotel.dto.Request.DetalleSolicitudRequest;
import com.proyecto.sistema_hotel.servicios_hotel.dto.Response.DetalleSolicitudResponse;
import com.proyecto.sistema_hotel.servicios_hotel.entity.SolicitudServicioEntity;

public interface ProcesadorDetalleSolicitud<T extends DetalleSolicitudRequest, R extends DetalleSolicitudResponse> {

    String getTipoServicio();

    void procesarCreacion(T requestDetalle, SolicitudServicioEntity solicitudBase);

    R obtenerDetalle(SolicitudServicioEntity solicitudBase);
}
