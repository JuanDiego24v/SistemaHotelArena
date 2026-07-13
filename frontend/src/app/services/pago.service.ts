import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, switchMap } from 'rxjs';
import { environment } from '../../environments/environment';

export interface PagoResponse {
  idPago: number;
  estadoPago: string;
  monto: number;
  fechaPago: string;
  idReserva?: number;
  idSolicitud?: number;
}

export interface CrearIntentoResponse {
  clientSecret: string;
  paymentIntentId: string;
}

@Injectable({
  providedIn: 'root'
})
export class PagoService {
  private apiUrl = `${environment.apiBaseUrl}/pagos`;

  constructor(private http: HttpClient) {}

  obtenerMisPagos(): Observable<PagoResponse[]> {
    return this.http.get<PagoResponse[]>(`${this.apiUrl}/mis-pagos`);
  }

  crearIntento(reservaId: number): Observable<CrearIntentoResponse> {
    return this.http.post<CrearIntentoResponse>(`${this.apiUrl}/crear-intento?reservaId=${reservaId}`, {});
  }

  confirmarPago(paymentIntentId: string, reservaId: number): Observable<PagoResponse> {
    return this.http.post<PagoResponse>(`${this.apiUrl}/confirmar?paymentIntentId=${paymentIntentId}&reservaId=${reservaId}`, {});
  }

  procesarPagoStripe(reservaId: number): Observable<PagoResponse> {
    return this.crearIntento(reservaId).pipe(
      switchMap((intento) => this.confirmarPago(intento.paymentIntentId, reservaId))
    );
  }

  crearIntentoSolicitud(solicitudId: number): Observable<CrearIntentoResponse> {
    return this.http.post<CrearIntentoResponse>(`${this.apiUrl}/crear-intento-solicitud?solicitudId=${solicitudId}`, {});
  }

  confirmarPagoSolicitud(paymentIntentId: string, solicitudId: number): Observable<PagoResponse> {
    return this.http.post<PagoResponse>(`${this.apiUrl}/confirmar-solicitud?paymentIntentId=${paymentIntentId}&solicitudId=${solicitudId}`, {});
  }

  procesarPagoSolicitud(solicitudId: number): Observable<PagoResponse> {
    return this.crearIntentoSolicitud(solicitudId).pipe(
      switchMap((intento) => this.confirmarPagoSolicitud(intento.paymentIntentId, solicitudId))
    );
  }
}
