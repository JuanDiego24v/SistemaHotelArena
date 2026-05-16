import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface ReservaResponse {
  idReserva: number;
  fechaInicio: string;
  fechaFin: string;
  estado: string;
  costoTotal: number;
  idCliente: number;
  idHabitacion: number;
  nombreCliente?: string;
  numeroHabitacion?: string;
}

export interface ClienteResponse {
  id: number;
  nombre: string;
  apellido: string;
  correo: string;
  telefono: string;
  documento: string;
}

@Injectable({
  providedIn: 'root'
})
export class RecepcionistaService {
  constructor(private http: HttpClient) {}

  // RESERVAS
  obtenerReservasHoy(): Observable<ReservaResponse[]> {
    return this.http.get<ReservaResponse[]>(`${environment.apiBaseUrl}/reservas/hoy`);
  }

  buscarReservas(filtros: any): Observable<ReservaResponse[]> {
    let params = new HttpParams();
    if (filtros.cliente) params = params.set('cliente', filtros.cliente);
    if (filtros.inicio) params = params.set('inicio', filtros.inicio);
    if (filtros.fin) params = params.set('fin', filtros.fin);
    if (filtros.estado) params = params.set('estado', filtros.estado);
    
    return this.http.get<ReservaResponse[]>(`${environment.apiBaseUrl}/reservas/busqueda`, { params });
  }

  checkIn(id: number): Observable<ReservaResponse> {
    return this.http.post<ReservaResponse>(`${environment.apiBaseUrl}/reservas/${id}/checkin`, {});
  }

  checkOut(id: number): Observable<ReservaResponse> {
    return this.http.post<ReservaResponse>(`${environment.apiBaseUrl}/reservas/${id}/checkout`, {});
  }

  cancelarReserva(id: number): Observable<ReservaResponse> {
    return this.http.put<ReservaResponse>(`${environment.apiBaseUrl}/reservas/${id}/cancelar`, {});
  }

  // CLIENTES
  buscarClientes(query: string): Observable<ClienteResponse[]> {
    return this.http.get<ClienteResponse[]>(`${environment.apiBaseUrl}/clientes/busqueda`, {
      params: new HttpParams().set('query', query)
    });
  }

  obtenerHistorialCliente(id: number): Observable<ReservaResponse[]> {
    return this.http.get<ReservaResponse[]>(`${environment.apiBaseUrl}/clientes/${id}/reservas`);
  }

  crearCliente(cliente: any): Observable<ClienteResponse> {
    return this.http.post<ClienteResponse>(`${environment.apiBaseUrl}/clientes`, cliente);
  }

  actualizarCliente(id: number, cliente: any): Observable<ClienteResponse> {
    return this.http.put<ClienteResponse>(`${environment.apiBaseUrl}/clientes/${id}`, cliente);
  }

  // HABITACIONES
  cambiarEstadoHabitacion(id: number, estado: string): Observable<any> {
    return this.http.patch(`${environment.apiBaseUrl}/habitaciones/${id}/estado`, null, {
      params: new HttpParams().set('estado', estado)
    });
  }

  obtenerHabitaciones(filtros?: any): Observable<any[]> {
    let params = new HttpParams();
    if (filtros?.estado) params = params.set('estado', filtros.estado);
    return this.http.get<any[]>(`${environment.apiBaseUrl}/habitaciones/filtro`, { params });
  }

  // PAGOS
  obtenerPagoReserva(idReserva: number): Observable<any> {
    return this.http.get(`${environment.apiBaseUrl}/pagos/reserva/${idReserva}`);
  }

  registrarPago(pago: any): Observable<any> {
    return this.http.post(`${environment.apiBaseUrl}/pagos`, pago);
  }
}
