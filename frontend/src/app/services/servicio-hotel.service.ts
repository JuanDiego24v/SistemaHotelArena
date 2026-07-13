import { Injectable, PLATFORM_ID, inject } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable, of } from 'rxjs';
import { environment } from '../../environments/environment';

export interface ServicioHotel {
  idServicio: number;
  nombre: string;
  descripcion: string;
  precio: number | null;
  disponible: boolean;
  requiereProgramacion: boolean;
  idCategoria: number;
  categoria: string;
  minutosMinimos: number | null;
  minutosMaximos: number | null;
}

export type EstadoSolicitudServicio =
  | 'PENDIENTE'
  | 'ACEPTADA'
  | 'CONFIRMADA'
  | 'CANCELADA'
  | 'EN_CURSO'
  | 'EXPIRADA'
  | 'COMPLETADA'
  | 'RECHAZADA';

export type TipoDetalleSolicitud =
  | 'AEROPUERTO'
  | 'BAR'
  | 'DESAYUNO'
  | 'ESTACIONAMIENTO'
  | 'EVENTO'
  | 'GIMNASIO'
  | 'LAVANDERIA'
  | 'LIMPIEZA'
  | 'PISCINA'
  | 'PLANCHADO'
  | 'RESTAURANTE'
  | 'ROOM_SERVICE'
  | 'SPA'
  | 'TAXI';

export interface DetalleSolicitudRequest {
  tipoServicio: TipoDetalleSolicitud;
  [key: string]: unknown;
}

export interface DetalleSolicitudResponse {
  [key: string]: unknown;
}

export interface SolicitudServicioRequest {
  idServicio: number;
  idReserva: number;
  observaciones?: string | null;
  detalle?: DetalleSolicitudRequest | null;
}

export interface SolicitudServicioResponse {
  idSolicitud: number;
  servicio: ServicioHotel;
  idReserva: number;
  estado: EstadoSolicitudServicio | string;
  fechaSolicitud: string;
  observaciones: string | null;
  costoTotal: number | null;
  detalle?: DetalleSolicitudResponse | null;
}

@Injectable({
  providedIn: 'root'
})
export class ServicioHotelService {
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);
  private apiUrl = `${environment.apiBaseUrl}/api/v1`;
  private solicitudesUrl = `${this.apiUrl}/solicitudes-servicio`;

  private isBrowser(): boolean {
    return isPlatformBrowser(this.platformId);
  }

  listarServicios(): Observable<ServicioHotel[]> {
    if (!this.isBrowser()) return of([]);
    return this.http.get<ServicioHotel[]>(`${this.apiUrl}/servicios`);
  }

  crearSolicitud(request: SolicitudServicioRequest): Observable<SolicitudServicioResponse> {
    return this.http.post<SolicitudServicioResponse>(this.solicitudesUrl, request);
  }

  obtenerMisSolicitudes(): Observable<SolicitudServicioResponse[]> {
    if (!this.isBrowser()) return of([]);
    return this.http.get<SolicitudServicioResponse[]>(`${this.solicitudesUrl}/mis-solicitudes`);
  }

  obtenerSolicitudPorId(idSolicitud: number): Observable<SolicitudServicioResponse> {
    return this.http.get<SolicitudServicioResponse>(`${this.solicitudesUrl}/${idSolicitud}`);
  }

  cancelarSolicitud(idSolicitud: number): Observable<SolicitudServicioResponse> {
    return this.http.put<SolicitudServicioResponse>(`${this.solicitudesUrl}/${idSolicitud}/cancelar`, null);
  }

  validarTiempoSolicitud(idSolicitud: number): Observable<boolean> {
    return this.http.get<boolean>(`${this.solicitudesUrl}/${idSolicitud}/validar-tiempo`);
  }

  cancelarSolicitudesExpiradas(): Observable<void> {
    return this.http.put<void>(`${this.solicitudesUrl}/cancelar-expiradas`, null);
  }

  obtenerSolicitudesPendientes(): Observable<SolicitudServicioResponse[]> {
    if (!this.isBrowser()) return of([]);
    return this.http.get<SolicitudServicioResponse[]>(`${this.solicitudesUrl}/pendientes`);
  }

  obtenerDetalleSolicitud(idSolicitud: number): Observable<SolicitudServicioResponse> {
    return this.http.get<SolicitudServicioResponse>(`${this.solicitudesUrl}/detalle/${idSolicitud}`);
  }

  aceptarSolicitud(idSolicitud: number): Observable<SolicitudServicioResponse> {
    return this.http.put<SolicitudServicioResponse>(`${this.solicitudesUrl}/${idSolicitud}/aceptar`, null);
  }

  rechazarSolicitud(idSolicitud: number): Observable<SolicitudServicioResponse> {
    return this.http.put<SolicitudServicioResponse>(`${this.solicitudesUrl}/${idSolicitud}/rechazar`, null);
  }

  actualizarEstado(
    idSolicitud: number,
    estado: EstadoSolicitudServicio
  ): Observable<SolicitudServicioResponse> {
    const params = new HttpParams().set('estado', estado);
    return this.http.put<SolicitudServicioResponse>(
      `${this.solicitudesUrl}/${idSolicitud}/estado`,
      null,
      { params }
    );
  }
}