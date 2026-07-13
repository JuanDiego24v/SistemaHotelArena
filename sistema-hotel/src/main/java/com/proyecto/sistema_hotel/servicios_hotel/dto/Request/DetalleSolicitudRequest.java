package com.proyecto.sistema_hotel.servicios_hotel.dto.Request;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME, 
    include = JsonTypeInfo.As.PROPERTY, 
    property = "tipoServicio"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SolicitudAeropuertoRequest.class, name = "AEROPUERTO"),
    @JsonSubTypes.Type(value = SolicitudBarRequest.class, name = "BAR"),
    @JsonSubTypes.Type(value = SolicitudDesayunoRequest.class, name = "DESAYUNO"),
    @JsonSubTypes.Type(value = SolicitudEstacionamientoRequest.class, name = "ESTACIONAMIENTO"),
    @JsonSubTypes.Type(value = SolicitudEventoRequest.class, name = "EVENTO"),
    @JsonSubTypes.Type(value = SolicitudGimnasioRequest.class, name = "GIMNASIO"),
    @JsonSubTypes.Type(value = SolicitudLavanderiaRequest.class, name = "LAVANDERIA"),
    @JsonSubTypes.Type(value = SolicitudLimpiezaRequest.class, name = "LIMPIEZA"),
    @JsonSubTypes.Type(value = SolicitudPiscinaRequest.class, name = "PISCINA"),
    @JsonSubTypes.Type(value = SolicitudPlanchadoRequest.class, name = "PLANCHADO"),
    @JsonSubTypes.Type(value = SolicitudRestauranteRequest.class, name = "RESTAURANTE"),
    @JsonSubTypes.Type(value = SolicitudRoomServiceRequest.class, name = "ROOM_SERVICE"),
    @JsonSubTypes.Type(value = SolicitudSpaRequest.class, name = "SPA"),
    @JsonSubTypes.Type(value = SolicitudTaxiRequest.class, name = "TAXI")
})
public abstract class DetalleSolicitudRequest {
}
